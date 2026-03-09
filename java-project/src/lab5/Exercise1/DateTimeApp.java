package lab5.Exercise1;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class DateTimeApp extends JFrame {

    private final JLabel dateLabel;
    private final JLabel timeLabel;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public DateTimeApp() {
        setTitle("Date and Time");
        setSize(450, 200);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        dateLabel = new JLabel();
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        timeLabel = new JLabel();
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(dateLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(timeLabel);

        add(panel);

        Timer timer = new Timer(1000, e -> updateDateTime());
        timer.start();
        updateDateTime();
    }

    private void updateDateTime() {
        LocalDateTime now = LocalDateTime.now();
        dateLabel.setText(now.format(DATE_FORMATTER));
        timeLabel.setText(now.format(TIME_FORMATTER));
    }

    public static void main(String[] args) {
        DateTimeApp app = new DateTimeApp(); 
        app.setVisible(true);
    }
}
