package com.stalemated.slotaccents.border;

import com.stalemated.lib.predicate.target.TargetMatcher;
import com.stalemated.lib.predicate.target.TargetMatcherFactory;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.function.Consumer;

public final class ColorRules {
    public static final ColorRules NONE = new ColorRules(List.of());

    private final List<CompiledRule> rules;

    private ColorRules(List<CompiledRule> rules) {
        this.rules = rules;
    }

    public static ColorRules compile(Map<String, ColorRule> rulesByName, Consumer<String> warnings) {
        List<CompiledRule> compiled = new ArrayList<>();
        rulesByName.forEach((name, rule) -> compiled.add(new CompiledRule(matchersOf(name, rule, warnings), rule.color.getValue())));
        return new ColorRules(compiled);
    }

    public OptionalInt colorOf(ItemStack stack) {
        return rules.stream().filter(rule -> rule.matches(stack)).mapToInt(CompiledRule::color).findFirst();
    }

    private static List<TargetMatcher> matchersOf(String name, ColorRule rule, Consumer<String> warnings) {
        List<TargetMatcher> matchers = new ArrayList<>();
        for (String target : rule.targets) {
            try {
                matchers.add(TargetMatcherFactory.create(target));
            } catch (IllegalArgumentException invalidTarget) {
                warnings.accept("Color rule '" + name + "' skips a target. " + invalidTarget.getMessage());
            }
        }
        return matchers;
    }

    private record CompiledRule(List<TargetMatcher> targets, int color) {
        private boolean matches(ItemStack stack) {
            return targets.stream().anyMatch(target -> target.matches(stack));
        }
    }
}
