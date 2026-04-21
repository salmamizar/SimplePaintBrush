package utils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;


public class FileManager {


    public static void save(BufferedImage img, File file) throws IOException {
        if (img == null) {
            throw new IOException("No image data to save.");
        }

        ImageIO.write(img, "png", file);
    }


    public static BufferedImage load(File file) throws IOException {
        if (!file.exists()) {
            throw new IOException("File not found.");
        }
        return ImageIO.read(file);
    }
}