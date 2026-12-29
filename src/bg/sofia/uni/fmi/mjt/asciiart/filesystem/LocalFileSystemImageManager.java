package bg.sofia.uni.fmi.mjt.asciiart.filesystem;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class LocalFileSystemImageManager implements FileSystemImageManager {
    @Override
    public BufferedImage loadImage(File imageFile) throws IOException {
        if (imageFile == null) {
            throw new IllegalArgumentException("File must not be null");
        }
        if (!imageFile.exists()) {
            throw new IOException("The given file doesnt exist");
        }
        if (!imageFile.isFile()) {
            throw new IOException("The given file is not a regular file");
        }

        BufferedImage image = ImageIO.read(imageFile);
        if (image == null) {
            throw new IOException("The given file's format isn't supported");
        }
        return image;
    }

    @Override
    public List<BufferedImage> loadImagesFromDirectory(File imagesDirectory) throws IOException {
        if (imagesDirectory == null) {
            throw new IllegalArgumentException("Directory must not be null");
        }
        if (!imagesDirectory.exists()) {
            throw new IOException("The given file directory does not exist");
        }
        if (!imagesDirectory.isDirectory()) {
            throw new IOException("The given file is not a directory");
        }

        File[] files = imagesDirectory.listFiles();
        if (files == null) {
            throw new IOException("Failed to read the given directory");
        }

        List<BufferedImage> images = new ArrayList<>();
        for (File file : files) {
            images.add(loadImage(file));
        }

        return images;
    }

    @Override
    public void saveAsciiArt(String asciiArt, File textFile) throws IOException {
        if (asciiArt == null) {
            throw new IllegalArgumentException("AsciiArt must not be null");
        }
        if (textFile == null) {
            throw new IllegalArgumentException("TextFile must not be null");
        }
        if (textFile.exists()) {
            throw new IOException("The given file already exists");
        }

        File parent = textFile.getAbsoluteFile().getParentFile();
        if (parent == null || !parent.isDirectory()) {
            throw new IOException("Parent directory does not exist: " + textFile);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(textFile, StandardCharsets.UTF_8))) {
            writer.write(asciiArt);
        }
    }
}
