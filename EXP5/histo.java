import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;

public class histo extends JPanel {
    private BufferedImage[] images;
    private int[][] histograms;
    private String[] labels = {"Dark", "Light", "Low Contrast", "High Contrast"};

    public histo(String[] imagePaths) {
        try {
            images = new BufferedImage[imagePaths.length];
            histograms = new int[imagePaths.length][256];

            for (int k = 0; k < imagePaths.length; k++) {
                images[k] = ImageIO.read(new File(imagePaths[k]));
                buildHistogram(images[k], histograms[k]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void buildHistogram(BufferedImage img, int[] hist) {
        int width = img.getWidth();
        int height = img.getHeight();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                int gray = (rgb >> 16) & 0xff; 
                hist[gray]++;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int chartWidth = getWidth() / histograms.length;
        int chartHeight = getHeight() - 50;
        for (int i = 0; i < histograms.length; i++) {
            int[] hist = histograms[i];

            // Find max frequency for scaling
            int max = 0;
            for (int v : hist) if (v > max) max = v;

            // Draw histogram
            int offsetX = i * chartWidth;
            g2.setColor(Color.BLACK);
            g2.drawString(labels[i], offsetX + chartWidth / 3, 20);

            g2.setColor(Color.GRAY);
            for (int x = 0; x < 256; x++) {
                int value = (int) (((double) hist[x] / max) * (chartHeight - 40));
                g2.drawLine(offsetX + x, chartHeight, offsetX + x, chartHeight - value);
            }

            // Draw border
            g2.setColor(Color.BLACK);
            g2.drawRect(offsetX, 30, 256, chartHeight - 30);
        }
    }

    public static void main(String[] args) {
        // 🔹 Replace with your own image file paths
        String[] paths = {
            "dark.png",
            "light.png",
            "lowcontrast.png",
            "highcontrast.png"
        };

        JFrame frame = new JFrame("Grayscale Histograms");
        histo panel = new histo(paths);
        frame.add(panel);
        frame.setSize(1100, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
