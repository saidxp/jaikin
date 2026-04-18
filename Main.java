
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(" JAIKIN ");
            JaikinPanel panel = new JaikinPanel();
            frame.setSize(800, 600);
            frame.setResizable(false);
            frame.add(panel);
            frame.getContentPane().setBackground(Color.BLACK);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            Timer timer = new Timer(16, e -> {
                long now = System.nanoTime();
                if (panel.getLastFrameTime() == 0) {
                    panel.setLastFrameTime(now);
                    return;
                }

                double deltaTime = (now - panel.getLastFrameTime()) / 1_000_000_000.0;
                panel.setLastFrameTime(now);

                panel.update(deltaTime);
                panel.repaint();
            });
            timer.start();
        });
    }
}