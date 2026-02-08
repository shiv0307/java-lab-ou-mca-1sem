import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;

class ImageGrayScaleDemo extends JPanel {

    BufferedImage image;

    ImageGrayScaleDemo() {
        try {
            BufferedImage original =
                    ImageIO.read(new File("input.jpeg"));

            int width = original.getWidth();
            int height = original.getHeight();

            image = new BufferedImage(
                    width, height, BufferedImage.TYPE_INT_RGB);

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {

                    Color c = new Color(original.getRGB(x, y));

                    int red = c.getRed();
                    int green = c.getGreen();
                    int blue = c.getBlue();

                    int gray = (red + green + blue) / 3;

                    Color grayColor =
                            new Color(gray, gray, gray);

                    image.setRGB(x, y, grayColor.getRGB());
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, this);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Gray Scale Image");
        ImageGrayScaleDemo panel = new ImageGrayScaleDemo();

        frame.add(panel);
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
