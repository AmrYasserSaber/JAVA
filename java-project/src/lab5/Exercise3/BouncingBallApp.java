package lab5.Exercise3;

import javax.swing.*;
import java.awt.*;

public class BouncingBallApp extends JFrame {

    public BouncingBallApp() {
        setTitle("Bouncing Ball");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        BallPanel ballPanel = new BallPanel();
        add(ballPanel);

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BouncingBallApp app = new BouncingBallApp();
            app.setVisible(true);
        });
    }
}

class BallPanel extends JPanel {

    private static final int BALL_RADIUS = 25;
    private static final Color BALL_COLOR = new Color(255, 100, 100);

    private int x, y;
    private int dx = 4, dy = 4;

    public BallPanel() {
        setBackground(new Color(25, 25, 35));
        setPreferredSize(new Dimension(600, 500));
        x = 100;
        y = 100;

        Timer timer = new Timer(16, e -> updateAndRepaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(BALL_COLOR);
        g.fillOval(x - BALL_RADIUS, y - BALL_RADIUS, BALL_RADIUS * 2, BALL_RADIUS * 2);

        g.setColor(Color.WHITE);
        g.drawOval(x - BALL_RADIUS, y - BALL_RADIUS, BALL_RADIUS * 2, BALL_RADIUS * 2);
    }

    private void updateAndRepaint() {
        int width = getWidth();
        int height = getHeight();

        x += dx;
        y += dy;

        if (x - BALL_RADIUS <= 0) {
            x = BALL_RADIUS;
            dx = -dx;
        }
        if (x + BALL_RADIUS >= width) {
            x = width - BALL_RADIUS;
            dx = -dx;
        }
        if (y - BALL_RADIUS <= 0) {
            y = BALL_RADIUS;
            dy = -dy;
        }
        if (y + BALL_RADIUS >= height) {
            y = height - BALL_RADIUS;
            dy = -dy;
        }

        repaint();
    }
}
