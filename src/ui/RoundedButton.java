package ui;

import utils.ThemeManager;

import javax.swing.JButton;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * A highly customized JButton with rounded corners, smooth hover animations,
 * soft shadows, and clean typography.
 */
public class RoundedButton extends JButton {
    private final int cornerRadius = 25;
    private Color defaultColor;
    private Color hoverColor;
    private Color currentColor;
    private Timer animationTimer;
    private float alpha = 0.0f;
    private boolean isHovered = false;

    public RoundedButton(String text) {
        this(text, ThemeManager.getInstance().getAccentColor(), ThemeManager.getInstance().getAccentHoverColor());
    }

    public RoundedButton(String text, Color baseColor, Color hoverColor) {
        super(text);
        this.defaultColor = baseColor;
        this.hoverColor = hoverColor;
        this.currentColor = baseColor;

        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setFont(ThemeManager.getInstance().getBoldFont());
        setForeground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isEnabled()) {
                    isHovered = true;
                    startAnimation();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (isEnabled()) {
                    isHovered = false;
                    startAnimation();
                }
            }
        });
    }

    public void setColors(Color baseColor, Color hoverColor) {
        this.defaultColor = baseColor;
        this.hoverColor = hoverColor;
        this.currentColor = baseColor;
        repaint();
    }

    @Override
    public void setEnabled(boolean b) {
        super.setEnabled(b);
        if (!b) {
            currentColor = new Color(156, 163, 175); // Disabled gray color
            isHovered = false;
        } else {
            currentColor = defaultColor;
        }
        repaint();
    }

    private void startAnimation() {
        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
        }
        animationTimer = new Timer(15, e -> {
            if (isHovered && alpha < 1.0f) {
                alpha += 0.1f;
            } else if (!isHovered && alpha > 0.0f) {
                alpha -= 0.1f;
            } else {
                ((Timer) e.getSource()).stop();
            }
            alpha = Math.max(0.0f, Math.min(1.0f, alpha));

            int r = (int) (defaultColor.getRed() * (1 - alpha) + hoverColor.getRed() * alpha);
            int g = (int) (defaultColor.getGreen() * (1 - alpha) + hoverColor.getGreen() * alpha);
            int b = (int) (defaultColor.getBlue() * (1 - alpha) + hoverColor.getBlue() * alpha);
            currentColor = new Color(r, g, b);

            repaint();
        });
        animationTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isEnabled()) {
            g2d.setColor(new Color(0, 0, 0, 40));
            g2d.fillRoundRect(0, 4, getWidth(), getHeight() - 4, cornerRadius, cornerRadius);
        }

        g2d.setColor(currentColor);
        g2d.fillRoundRect(0, 0, getWidth(), getHeight() - 4, cornerRadius, cornerRadius);

        g2d.dispose();
        super.paintComponent(g);
    }
}