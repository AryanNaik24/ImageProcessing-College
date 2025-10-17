import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ManualMorphologyGray {

    public static void main(String[] args) {
        try {
            // Load grayscale image
            BufferedImage gray = ImageIO.read(new File("image.png"));
            if (gray == null) {
                System.out.println("Error: Could not read image!");
                return;
            }

            // Apply erosion and dilation manually
            BufferedImage eroded = erode(gray, 3);
            BufferedImage dilated = dilate(gray, 3);

            // Save results
            ImageIO.write(eroded, "png", new File("eroded_gray.png"));
            ImageIO.write(dilated, "png", new File("dilated_gray.png"));

            System.out.println("Erosion and Dilation completed successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Manual erosion for grayscale image
    public static BufferedImage erode(BufferedImage src, int kernelSize) {
        int width = src.getWidth();
        int height = src.getHeight();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);
        int offset = kernelSize / 2;

        for (int y = offset; y < height - offset; y++) {
            for (int x = offset; x < width - offset; x++) {
                int minVal = 255; // start high
                for (int ky = -offset; ky <= offset; ky++) {
                    for (int kx = -offset; kx <= offset; kx++) {
                        int pixel = src.getRGB(x + kx, y + ky) & 0xFF;
                        if (pixel < minVal) {
                            minVal = pixel;
                        }
                    }
                }
                int newRGB = (0xFF << 24) | (minVal << 16) | (minVal << 8) | minVal;
                result.setRGB(x, y, newRGB);
            }
        }
        return result;
    }

    // Manual dilation for grayscale image
    public static BufferedImage dilate(BufferedImage src, int kernelSize) {
        int width = src.getWidth();
        int height = src.getHeight();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);
        int offset = kernelSize / 2;

        for (int y = offset; y < height - offset; y++) {
            for (int x = offset; x < width - offset; x++) {
                int maxVal = 0; // start low
                for (int ky = -offset; ky <= offset; ky++) {
                    for (int kx = -offset; kx <= offset; kx++) {
                        int pixel = src.getRGB(x + kx, y + ky) & 0xFF;
                        if (pixel > maxVal) {
                            maxVal = pixel;
                        }
                    }
                }
                int newRGB = (0xFF << 24) | (maxVal << 16) | (maxVal << 8) | maxVal;
                result.setRGB(x, y, newRGB);
            }
        }
        return result;
    }
}
