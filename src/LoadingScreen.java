import javax.swing.*;
import java.awt.*;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

class ImageSwitchTask extends TimerTask {
    private final JLabel imageLabel;
    private int currentIndex = 0;
    private final String[] images = {"1.jpg", "2.jpg", "3.jpg"};

    public ImageSwitchTask(JLabel imageLabel) {
        this.imageLabel = imageLabel;
    }

    @Override
    public void run() {
        SwingUtilities.invokeLater(() -> {
            ImageIcon icon = loadImage(images[currentIndex]);
            imageLabel.setIcon(icon);
            currentIndex = (currentIndex + 1) % images.length;
        });
    }

    private ImageIcon loadImage(String fileName) {
        try {
            ImageIcon icon = new ImageIcon(Objects.requireNonNull(
                    LoadingScreen.class.getResource("/" + fileName),
                    "Image not found: " + fileName
            ));
            Image scaled = icon.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (Exception e) {
            System.err.println("Image not found: " + fileName);
            return null;
        }
    }
}

public class LoadingScreen {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Loading...");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setBackground(new Color(30, 30, 30));
        imageLabel.setOpaque(true);
        imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        frame.add(imageLabel, BorderLayout.CENTER);
        frame.setSize(500, 350);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        Timer imageTimer = new Timer();

        imageTimer.scheduleAtFixedRate(new ImageSwitchTask(imageLabel), 0, 1000);
    }
}

