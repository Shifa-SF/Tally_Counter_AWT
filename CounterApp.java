
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class CounterApp extends Frame {

    int count = 0;

    public CounterApp() {

        setTitle("Digital Counter");
        setSize(900, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        add(new CounterPanel());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    class CounterPanel extends Canvas {

        int mouseX = -1, mouseY = -1;
        BufferedImage buffer;

        CounterPanel() {

            setBackground(new Color(10, 14, 28));

            addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    handleClick(e);
                }

                public void mouseExited(MouseEvent e) {
                    mouseX = -1;
                    mouseY = -1;
                    repaint();
                }
            });

            addMouseMotionListener(new MouseMotionAdapter() {
                public void mouseMoved(MouseEvent e) {
                    mouseX = e.getX();
                    mouseY = e.getY();
                    repaint();
                }
            });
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
                    width, height, BufferedImage.TYPE_INT_ARGB
                );
            }

            Graphics2D g2 = buffer.createGraphics();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Background
            g2.setColor(new Color(10, 14, 28));
            g2.fillRect(0, 0, width, height);

            // Glass card
            int cardX = (width - 550) / 2;
            int cardY = (height - 650) / 2;

            g2.setColor(new Color(255, 255, 255, 25));
            g2.fillRoundRect(cardX, cardY, 550, 650, 25, 25);

            g2.setColor(new Color(255, 255, 255, 100));
            g2.drawRoundRect(cardX, cardY, 550, 650, 25, 25);

            // Title
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 38));

            drawCenter(g2, "DIGITAL COUNTER",
                    width / 2, cardY + 65);

            // Subtitle
            g2.setFont(new Font("Arial", Font.PLAIN, 17));

            drawCenter(g2, "A simple counting experience",
                    width / 2, cardY + 105);

            // Number display
            int displayX = cardX + 70;
            int displayY = cardY + 150;

            g2.setColor(new Color(8, 16, 35));
            g2.fillRoundRect(displayX, displayY, 410, 145, 18, 18);

            String number = String.valueOf(count);

            g2.setFont(new Font("Arial", Font.BOLD, 75));

            FontMetrics fm = g2.getFontMetrics();

            int numberX = (width - fm.stringWidth(number)) / 2;
            int numberY = displayY + 100;

            // Number glow
            g2.setColor(new Color(0, 255, 240, 70));
            g2.drawString(number, numberX - 2, numberY);

            g2.setColor(new Color(0, 255, 240));
            g2.drawString(number, numberX, numberY);

            // Buttons
            int buttonY = cardY + 390;

            drawButton(g2, cardX + 70, buttonY,
                    "-", new Color(230, 70, 95));

            drawButton(g2, cardX + 217, buttonY,
                    "RESET", new Color(115, 85, 225));

            drawButton(g2, cardX + 365, buttonY,
                    "+", new Color(0, 220, 190));

            // Status
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.PLAIN, 17));

            String status = count == 0
                    ? "Counter is at zero!"
                    : "Counter updated successfully!";

            drawCenter(g2, status, width / 2, cardY + 520);

            g2.dispose();

            // Display drawing
            g.drawImage(buffer, 0, 0, this);
        }

        // Center text
        void drawCenter(Graphics2D g2, String text, int x, int y) {

            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(text,
                    x - fm.stringWidth(text) / 2, y);
        }

        // Draw buttons
        void drawButton(Graphics2D g2, int x, int y,
                        String text, Color color) {

            int w = 115, h = 60;

            boolean hover = mouseX >= x && mouseX <= x + w
                    && mouseY >= y && mouseY <= y + h;

            g2.setColor(hover ? color.brighter() : color);
            g2.fillRoundRect(x, y, w, h, 12, 12);

            g2.setColor(Color.WHITE);
            g2.drawRoundRect(x, y, w, h, 12, 12);

            g2.setFont(new Font("Arial", Font.BOLD, 22));

            FontMetrics fm = g2.getFontMetrics();

            int textX = x + (w - fm.stringWidth(text)) / 2;
            int textY = y + (h + fm.getAscent()) / 2 - 5;

            g2.drawString(text, textX, textY);
        }

        // Button click functionality
        void handleClick(MouseEvent e) {

            int cardX = (getWidth() - 550) / 2;
            int buttonY = (getHeight() - 650) / 2 + 390;

            int x = e.getX();
            int y = e.getY();

            if (y >= buttonY && y <= buttonY + 60) {

                if (x >= cardX + 70 && x <= cardX + 185) {
                    count = Math.max(0, count - 1);
                }

                else if (x >= cardX + 217 && x <= cardX + 332) {
                    count = 0;
                }

                else if (x >= cardX + 365 && x <= cardX + 480) {
                    count++;
                }
            }

            repaint();
        }
    }

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> new CounterApp());
    }
}
