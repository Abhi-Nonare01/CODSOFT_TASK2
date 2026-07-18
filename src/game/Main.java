package game;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Dimension;

/**
 * Entry point for GradeMaster2026.
 * Sets up the main window frame and launches the Grade Calculator dashboard.
 */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("CrossPlatformLookAndFeel not available. Using default.");
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("GradeMaster 2026 - CodeSoft Java Internship");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setMinimumSize(new Dimension(1000, 700));
            frame.setPreferredSize(new Dimension(1250, 800)); // Slightly wider to accommodate dual inputs

            GradeCalculator app = new GradeCalculator();
            frame.setContentPane(app);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}