package lab5.Exercise2;

import javax.swing.*;
import java.awt.*;


public class TextMarqueeApp extends JFrame {

    public TextMarqueeApp() {
        setTitle("Text Marquee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 120);
        setLocationRelativeTo(null);

        MarqueePanel marqueePanel = new MarqueePanel(
                "Welcome to Java !!");
        add(marqueePanel);

        marqueePanel.startMarquee();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TextMarqueeApp app = new TextMarqueeApp();
            app.setVisible(true);
        });
    }
}


class MarqueePanel extends JPanel {

    private final String text;
    private int xPosition;
    private final Timer timer;

    public MarqueePanel(String text) {
        this.text = text;
        setBackground(new Color(30, 30, 40));
        setPreferredSize(new Dimension(600, 80));

        xPosition = 600;

        timer = new Timer(30, e -> {
            FontMetrics fm = getFontMetrics(getFont().deriveFont(Font.BOLD, 24f));
            int textWidth = fm.stringWidth(text);

            xPosition -= 2;
            if (xPosition + textWidth < 0) {
                xPosition = getWidth();
            }
            repaint();
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(new Font("Segoe UI", Font.BOLD, 24));
        g.setColor(new Color(100, 200, 255));

        FontMetrics fm = g.getFontMetrics();
        int y = getHeight() / 2 + fm.getAscent() / 2 - 5;

        g.drawString(text, xPosition, y);
    }

    public void startMarquee() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }
}

