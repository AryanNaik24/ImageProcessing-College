import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageSharpening {
    public static void main(String[] args) {
        try {
            // Load the input image
            File inputFile = new File("input.jpg"); // replace with your image
            BufferedImage inputImage = ImageIO.read(inputFile);

            // Define a sharpening kernel
            float[] sharpenKernel = {
                0.0f, -1.0f,  0.0f,
               -1.0f,  5.0f, -1.0f,
                0.0f, -1.0f,  0.0f
            };

            Kernel kernel = new Kernel(3, 3, sharpenKernel);
            ConvolveOp convolveOp = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);

            // Apply the sharpening filter
            BufferedImage sharpenedImage = convolveOp.filter(inputImage, null);

            // Save the result
            File outputFile = new File("sharpened.jpg");
            ImageIO.write(sharpenedImage, "jpg", outputFile);

            System.out.println("Sharpened image saved as sharpened.jpg");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
