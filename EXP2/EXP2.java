import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

import java.awt.*;


public class EXP2 {

    public static void main(String[] args) {


        int width = 800;
        int height = 800;

        // Create BufferedImage
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // Loop over each pixel
        for (int x = 0; x < width; x++) {
            // Compute gradient factor t from 0.0 (black) to 1.0 (white)
            float t = (float) x / (width - 1);
            int gray = (int) (t * 255); // Same value for R, G, B

            int rgb = (gray << 16) | (gray << 8) | gray; // Pack into RGB int

            // Set pixel color for the whole column
            for (int y = 0; y < height; y++) {
                image.setRGB(x, y, rgb);
            }
        }

        // Save the image
        try {
            File output = new File("processed_images/black_to_white_gradient2.png");
            output.getParentFile().mkdirs(); // Ensure folder exists
            ImageIO.write(image, "png", output);
            System.out.println("Image saved to: " + output.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
