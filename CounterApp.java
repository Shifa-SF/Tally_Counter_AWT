
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class CounterApp extends Frame {

    int count = 0;

    public CounterApp() {

        setTitle("Digital Counter");
        setSize(900, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        CounterPanel panel = new CounterPanel();
        add(panel);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    class CounterPanel extends Canvas
            implements MouseListener, MouseMotionListener {

        BufferedImage backgroundImage;
        BufferedImage buffer;

        int mouseX = -1;
        int mouseY = -1;

        CounterPanel() {

            setBackground(new Color(10, 14, 28));

            try {
                backgroundImage =
                    ImageIO.read(new File("background.jpg"));
            } catch (IOException e) {
                System.out.println("Background image not found.");
            }

            addMouseListener(this);
            addMouseMotionListener(this);
        }

        @Override
        public void update(Graphics g) {
            paint(g);
        }

        @Override
        public void paint(Graphics g) {

            int width = getWidth();
            int height = getHeight();

            if (buffer == null ||
                buffer.getWidth() != width ||
                buffer.getHeight() != height) {

                buffer = new BufferedImage(
                    width, height,
                    BufferedImage.TYPE_INT_ARGB
                );
            }

            Graphics2D g2 = buffer.createGraphics();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Background image
            if (backgroundImage != null) {

                g2.drawImage(
                    backgroundImage,
                    0, 0, width, height, this
                );

            } else {

                g2.setColor(new Color(10, 14, 28));
                g2.fillRect(0, 0, width, height);
            }

            // Dark overlay
            g2.setColor(new Color(5, 8, 20, 190));
            g2.fillRect(0, 0, width, height);

            // Glass effect card
            int cardWidth = 550;
            int cardHeight = 650;

            int cardX = (width - cardWidth) / 2;
            int cardY = (height - cardHeight) / 2;

            g2.setColor(new Color(255, 255, 255, 25));

            g2.fillRoundRect(
                cardX, cardY,
                cardWidth, cardHeight,
                25, 25
            );

            g2.setColor(new Color(255, 255, 255, 100));

            g2.setStroke(new BasicStroke(1));

            g2.drawRoundRect(
                cardX, cardY,
                cardWidth, cardHeight,
                25, 25
            );

            // Title
            g2.setColor(Color.WHITE);

            g2.setFont(
                new Font("Arial", Font.BOLD, 38)
            );

            drawCenter(
                g2,
                "DIGITAL COUNTER",
                width / 2,
                cardY + 65
            );

            // Subtitle
            g2.setFont(
                new Font("Arial", Font.PLAIN, 17)
            );

            drawCenter(
                g2,
                "A simple counting experience",
                width / 2,
                cardY + 105
            );

            // Number display
            int displayX = cardX + 70;
            int displayY = cardY + 150;
            int displayWidth = cardWidth - 140;
            int displayHeight = 145;

            g2.setColor(new Color(8, 16, 35));

            g2.fillRoundRect(
                displayX, displayY,
                displayWidth, displayHeight,
                18, 18
            );

            // Display counter number
            g2.setFont(
                new Font("Arial", Font.BOLD, 75)
            );

            String number = String.valueOf(count);

            FontMetrics fm = g2.getFontMetrics();

            int numberX =
                (width - fm.stringWidth(number)) / 2;

            int numberY = displayY + 100;

            // Number glow effect
            g2.setColor(
                new Color(0, 255, 240, 70)
            );

            g2.drawString(
                number,
                numberX - 2,
                numberY
            );

            // Actual number
            g2.setColor(
                new Color(0, 255, 240)
            );

            g2.drawString(
                number,
                numberX,
                numberY
            );

            // Button positions
            int buttonY = cardY + 390;

            int buttonWidth = 115;
            int buttonHeight = 60;

            int minusX = cardX + 70;
            int resetX = cardX + 217;
            int plusX = cardX + 365;

            // Minus button
            drawButton(
                g2,
                minusX, buttonY,
                buttonWidth, buttonHeight,
                "-",
                new Color(230, 70, 95)
            );

            // Reset button
            drawButton(
                g2,
                resetX, buttonY,
                buttonWidth, buttonHeight,
                "RESET",
                new Color(115, 85, 225)
            );

            // Plus button
            drawButton(
                g2,
                plusX, buttonY,
                buttonWidth, buttonHeight,
                "+",
                new Color(0, 220, 190)
            );

            // Status message
            g2.setColor(Color.WHITE);

            g2.setFont(
                new Font("Arial", Font.PLAIN, 17)
            );

            String status;

            if (count == 0) {
                status = "Counter is at zero!";
            } else {
                status = "Counter updated successfully!";
            }

            drawCenter(
                g2,
                status,
                width / 2,
                cardY + 520
            );

            g2.dispose();

            // Display the completed drawing
            g.drawImage(buffer, 0, 0, this);
        }

        // Center text method
        void drawCenter(
                Graphics2D g2,
                String text,
                int x,
                int y) {

            FontMetrics fm = g2.getFontMetrics();

            int textX =
                x - fm.stringWidth(text) / 2;

            g2.drawString(text, textX, y);
        }

        // Button drawing method
        void drawButton(
                Graphics2D g2,
                int x, int y,
                int w, int h,
                String text,
                Color color) {

            boolean hover =
                mouseX >= x && mouseX <= x + w &&
                mouseY >= y && mouseY <= y + h;

            if (hover) {
                g2.setColor(color.brighter());
            } else {
                g2.setColor(color);
            }

            g2.fillRoundRect(
                x, y, w, h, 12, 12
            );

            g2.setColor(Color.WHITE);

            g2.setStroke(
                new BasicStroke(1.5f)
            );

            g2.drawRoundRect(
                x, y, w, h, 12, 12
            );

            g2.setFont(
                new Font("Arial", Font.BOLD, 22)
            );

            FontMetrics fm = g2.getFontMetrics();

            int textX =
                x + (w - fm.stringWidth(text)) / 2;

            int textY =
                y + (h + fm.getAscent()) / 2 - 5;

            g2.drawString(
                text, textX, textY
            );
        }

        // Mouse click functionality
        @Override
        public void mouseClicked(MouseEvent e) {

            int width = getWidth();
            int height = getHeight();

            int cardWidth = 550;
            int cardHeight = 650;

            int cardX = (width - cardWidth) / 2;
            int cardY = (height - cardHeight) / 2;

            int buttonY = cardY + 390;

            int buttonWidth = 115;
            int buttonHeight = 60;

            int minusX = cardX + 70;
            int resetX = cardX + 217;
            int plusX = cardX + 365;

            int x = e.getX();
            int y = e.getY();

            if (y >= buttonY &&
                y <= buttonY + buttonHeight) {

                // Minus button
                if (x >= minusX &&
                    x <= minusX + buttonWidth) {

                    count = Math.max(0, count - 1);
                }

                // Reset button
                else if (x >= resetX &&
                         x <= resetX + buttonWidth) {

                    count = 0;
                }

                // Plus button
                else if (x >= plusX &&
                         x <= plusX + buttonWidth) {

                    count++;
                }
            }

            repaint();
        }

        // Mouse movement
        @Override
        public void mouseMoved(MouseEvent e) {

            mouseX = e.getX();
            mouseY = e.getY();

            repaint();
        }

        @Override
        public void mouseExited(MouseEvent e) {

            mouseX = -1;
            mouseY = -1;

            repaint();
        }

        @Override
        public void mousePressed(MouseEvent e) {}

        @Override
        public void mouseReleased(MouseEvent e) {}

        @Override
        public void mouseEntered(MouseEvent e) {}

        @Override
        public void mouseDragged(MouseEvent e) {}
    }

    // Main method
    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {
            new CounterApp();
        });
    }
}
