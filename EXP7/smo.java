import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class smo {

    // --- Simple Averaging Filter ---
    public static BufferedImage simpleAverageFilter(BufferedImage img, int kernelSize) {
        int width = img.getWidth();
        int height = img.getHeight();
        BufferedImage output = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        int offset = kernelSize / 2;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rSum = 0, gSum = 0, bSum = 0;
                int count = 0;

                for (int ky = -offset; ky <= offset; ky++) {
                    for (int kx = -offset; kx <= offset; kx++) {
                        int nx = x + kx;
                        int ny = y + ky;

                        if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                            int rgb = img.getRGB(nx, ny);
                            int r = (rgb >> 16) & 0xFF;
                            int g = (rgb >> 8) & 0xFF;
                            int b = rgb & 0xFF;
                            rSum += r;
                            gSum += g;
                            bSum += b;
                            count++;
                        }
                    }
                }

                int rAvg = rSum / count;
                int gAvg = gSum / count;
                int bAvg = bSum / count;
                int newPixel = (rAvg << 16) | (gAvg << 8) | bAvg;
                output.setRGB(x, y, newPixel);
            }
        }
        return output;
    }

    // --- Generate Gaussian Kernel ---
    public static double[][] generateGaussianKernel(int size, double sigma) {
        double[][] kernel = new double[size][size];
        double mean = size / 2.0;
        double sum = 0.0;

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                double exponent = -0.5 * (Math.pow((x - mean) / sigma, 2.0) + Math.pow((y - mean) / sigma, 2.0));
                kernel[y][x] = Math.exp(exponent);
                sum += kernel[y][x];
            }
        }

        // Normalize kernel
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                kernel[y][x] /= sum;
            }
        }

        return kernel;
    }

    // --- Gaussian Weighted Average Filter ---
    public static BufferedImage weightedAverageFilter(BufferedImage img, double[][] kernel) {
        int width = img.getWidth();
        int height = img.getHeight();
        BufferedImage output = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        int size = kernel.length;
        int offset = size / 2;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double rSum = 0.0, gSum = 0.0, bSum = 0.0;

                for (int ky = -offset; ky <= offset; ky++) {
                    for (int kx = -offset; kx <= offset; kx++) {
                        int nx = x + kx;
                        int ny = y + ky;

                        if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                            int rgb = img.getRGB(nx, ny);
                            int r = (rgb >> 16) & 0xFF;
                            int g = (rgb >> 8) & 0xFF;
                            int b = rgb & 0xFF;

                            double weight = kernel[ky + offset][kx + offset];
                            rSum += r * weight;
                            gSum += g * weight;
                            bSum += b * weight;
                        }
                    }
                }

                int rNew = (int) Math.round(rSum);
                int gNew = (int) Math.round(gSum);
                int bNew = (int) Math.round(bSum);

                rNew = Math.max(0, Math.min(255, rNew));
                gNew = Math.max(0, Math.min(255, gNew));
                bNew = Math.max(0, Math.min(255, bNew));

                int newPixel = (rNew << 16) | (gNew << 8) | bNew;
                output.setRGB(x, y, newPixel);
            }
        }
        return output;
    }

    // --- Main Method ---
    public static void main(String[] args) throws IOException {
        BufferedImage img = ImageIO.read(new File("input.jpg"));

        // Apply Simple Averaging (3x3)
        BufferedImage simple = simpleAverageFilter(img, 3);
        ImageIO.write(simple, "jpg", new File("output_simple.jpg"));

        // Apply Gaussian Weighted Averaging (5x5, σ=1.0)
        double[][] gaussianKernel = generateGaussianKernel(5, 1.0);
        BufferedImage gaussian = weightedAverageFilter(img, gaussianKernel);
        ImageIO.write(gaussian, "jpg", new File("output_gaussian.jpg"));

        System.out.println("✅ Done: output_simple.jpg and output_gaussian.jpg generated.");
    }
}
