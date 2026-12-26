package com.stalemated.slotaccents.pickup;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MarkIconTest {
    @ParameterizedTest
    @EnumSource
    void everyIconHasItsTexture(MarkIcon icon) throws IOException {
        String path = "/assets/" + icon.texture().getNamespace() + "/" + icon.texture().getPath();
        URL file = MarkIconTest.class.getResource(path);

        assertNotNull(file, path + " is missing");
        BufferedImage texture = ImageIO.read(file);
        assertEquals(MarkIcon.SIZE, texture.getWidth(), path + " width");
        assertEquals(MarkIcon.SIZE, texture.getHeight(), path + " height");
    }
}
