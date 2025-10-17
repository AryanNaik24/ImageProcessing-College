import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Exp4 {
    public static void main(String[] args) {
        try {
            // Load grayscale image
            File input = new File("greyscaleimg.jpg");
            BufferedImage grayImage = ImageIO.read(input);

            int width = grayImage.getWidth();
            int height = grayImage.getHeight();

            // Binary output image
            BufferedImage binaryImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_BINARY);

            int threshold = 192; // adjust as needed

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    // Pixel intensity (since it's grayscale, all channels are equal)
                    int pixel = grayImage.getRGB(x, y) & 0xFF;

                    if (pixel > threshold) {
                        binaryImage.setRGB(x, y, 0xFFFFFF); // white
                    } else {
                        binaryImage.setRGB(x, y, 0x000000); // black
                    }
                }
            }

            // Save result
            File output = new File("thresholded.png");
            ImageIO.write(binaryImage, "png", output);

            System.out.println("Thresholding complete! Saved as thresholded.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
