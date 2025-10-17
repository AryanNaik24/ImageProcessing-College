import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class EXP2 {

    public static void main(String[] args) {
      
        String inputFilePath = "input.jpg";
        String outputFilePath = "SadGCat.jpg";

        BufferedImage img = null;
        File inputFile = null;
        
        try {
            
            inputFile = new File(inputFilePath);
            img = ImageIO.read(inputFile);
        } catch (IOException e) {
            System.out.println("Error reading image: " + e);
            return;
        }

        int width = img.getWidth();
        int height = img.getHeight();

        // 2. Process each pixel
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                // Get pixel color integer (which contains ARGB data)
                int p = img.getRGB(x, y);

                // Extract Alpha, Red, Green, and Blue components
                int a = (p >> 24) & 0xff;
                int r = (p >> 16) & 0xff;
                int g = (p >> 8) & 0xff;
                int b = p & 0xff;

                // Calculate the average (grayscale intensity)
                int avg = (r + g + b) / 3;

                // Set the new grayscale pixel value:
                // Alpha is preserved, and R, G, B are all set to the calculated average.
                int newPixel = (a << 24) | (avg << 16) | (avg << 8) | avg;

                // Set the modified pixel back to the image
                img.setRGB(x, y, newPixel);
            }
        }

        // 3. Write the resulting image
        try {
            File outputFile = new File(outputFilePath);
            ImageIO.write(img, "jpg", outputFile);
            System.out.println("Grayscale image created successfully at " + outputFilePath);
        } catch (IOException e) {
            System.out.println("Error writing image: " + e);
        }
    }
}