package bg.sofia.uni.fmi.mjt.asciiart.filesystem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LocalFileSystemImageManagerTest {
    private final FileSystemImageManager manager = new LocalFileSystemImageManager();

    @TempDir
    Path tempDir;

    private File createSampleImage(String fileName, int width, int height) throws IOException {
        File file = tempDir.resolve(fileName).toFile();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        ImageIO.write(image, "png", file);
        return file;
    }

    @Test
    void loadImageReadsValidImageFile() throws IOException {
        File pngFile = createSampleImage("sample.png", 4, 2);

        BufferedImage loaded = manager.loadImage(pngFile);

        assertEquals(4, loaded.getWidth(), "Properly loaded image should have same width");
        assertEquals(2, loaded.getHeight(), "Properly loaded image should have same height");
    }

    @Test
    void loadImageRejectsNullFile() {
        assertThrows(IllegalArgumentException.class, () -> manager.loadImage(null),
                "Should throw when image is null");
    }

    @Test
    void loadImageRejectsDirectory() {
        File directory = tempDir.toFile();

        assertThrows(IOException.class, () -> manager.loadImage(directory),
                "Should throw when given a directory");
    }

    @Test
    void loadImageRejectsNonExistingFile() {
        File missing = tempDir.resolve("missing.png").toFile();

        assertThrows(IOException.class, () -> manager.loadImage(missing),
                "Should throw when the given image file doesnt exist");
    }

    @Test
    void loadImageRejectsUnsupportedFormat() throws IOException {
        File textFile = tempDir.resolve("notes.txt").toFile();
        Files.writeString(textFile.toPath(), "not an image", StandardCharsets.UTF_8);

        assertThrows(IOException.class, () -> manager.loadImage(textFile),
                "Should throw when given a file thats not an image");
    }

    @Test
    void loadImagesFromDirectoryLoadsAllImagesInDirectory() throws IOException {
        Path imagesDir = tempDir.resolve("images");
        Files.createDirectory(imagesDir);

        File first = imagesDir.resolve("one.png").toFile();
        File second = imagesDir.resolve("two.png").toFile();
        ImageIO.write(new BufferedImage(4, 4, BufferedImage.TYPE_INT_ARGB), "png", first);
        ImageIO.write(new BufferedImage(8, 8, BufferedImage.TYPE_INT_ARGB), "png", second);

        List<BufferedImage> images = manager.loadImagesFromDirectory(imagesDir.toFile());

        assertEquals(2, images.size(),"Should correctly load all images from directory");
    }

    @Test
    void loadImagesFromDirectoryRejectsNullDirectory() {
        assertThrows(IllegalArgumentException.class, () -> manager.loadImagesFromDirectory(null),
                "Should throw when directory is null");
    }

    @Test
    void loadImagesFromDirectoryRejectsNotExistingDirectory() {
        File missing = tempDir.resolve("missing").toFile();
        assertThrows(IOException.class, () -> manager.loadImagesFromDirectory(missing),
                "Should throw when directory does not exist");
    }

    @Test
    void loadImagesFromDirectoryRejectsNonDirectoryFile() throws IOException {
        File pngFile = createSampleImage("sample.png", 4, 2);
        assertThrows(IOException.class, () -> manager.loadImagesFromDirectory(pngFile),
                "Should throw when given file is not a directory");
    }

    @Test
    void saveAsciiArtWritesContentToNewFile() throws IOException {
        File outputFile = tempDir.resolve("art.txt").toFile();
        String art = "@@  ";

        manager.saveAsciiArt(art, outputFile);

        assertEquals(art, Files.readString(outputFile.toPath(), StandardCharsets.UTF_8));
    }

    @Test
    void saveAsciiArtRejectsNullAsciiArt() throws IOException {
        File artFile = tempDir.resolve("art.txt").toFile();
        assertThrows(IllegalArgumentException.class, () -> manager.saveAsciiArt(null, artFile),
                "Should throw when the ascii art to save is null");
    }

    @Test
    void saveAsciiArtRejectsNullFile() throws IOException {
        assertThrows(IllegalArgumentException.class, () -> manager.saveAsciiArt("  @@", null),
                "Should throw when the file is null");
    }

    @Test
    void saveAsciiArtRejectsAlreadyExistingFile() throws IOException {
        File existingFile = tempDir.resolve("existing.txt").toFile();
        Files.writeString(existingFile.toPath(), "@@  ", StandardCharsets.UTF_8);

        assertThrows(IOException.class, () -> manager.saveAsciiArt("  @@", existingFile),
                "Should throw when file already exists");
    }
}
