package utils;

import java.awt.Color;
import java.awt.Font;

/**
 * Manages the application theme, colors, and typography for GradeMaster2026.
 * Implements the Singleton pattern.
 * Provides support for Light and Dark themes.
 */
public class ThemeManager {
    private static ThemeManager instance;
    private boolean darkMode = true;

    // Dark Mode Palette
    private final Color darkGradientStart = new Color(15, 23, 42);
    private final Color darkGradientEnd = new Color(30, 27, 75);
    private final Color darkGlassColor = new Color(255, 255, 255, 12);
    private final Color darkGlassBorder = new Color(255, 255, 255, 30);
    private final Color darkTextPrimary = new Color(248, 250, 252);
    private final Color darkTextSecondary = new Color(148, 163, 184);
    private final Color darkInputBackground = new Color(30, 41, 59, 150);

    // Light Mode Palette
    private final Color lightGradientStart = new Color(241, 245, 249);
    private final Color lightGradientEnd = new Color(216, 180, 254);
    private final Color lightGlassColor = new Color(255, 255, 255, 180);
    private final Color lightGlassBorder = new Color(255, 255, 255, 220);
    private final Color lightTextPrimary = new Color(15, 23, 42);
    private final Color lightTextSecondary = new Color(71, 85, 105);
    private final Color lightInputBackground = new Color(255, 255, 255, 200);

    // Shared Status Colors
    private final Color accentColor = new Color(99, 102, 241);
    private final Color accentHoverColor = new Color(79, 70, 229);
    private final Color successColor = new Color(34, 197, 94);
    private final Color errorColor = new Color(239, 68, 68);
    private final Color warningColor = new Color(245, 158, 11);
    private final Color infoColor = new Color(56, 189, 248);

    // Typography
    private final Font displayFont = new Font("Segoe UI", Font.BOLD, 36);
    private final Font headerFont = new Font("Segoe UI", Font.BOLD, 24);
    private final Font subHeaderFont = new Font("Segoe UI", Font.BOLD, 16);
    private final Font normalFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font boldFont = new Font("Segoe UI", Font.BOLD, 14);

    private ThemeManager() {}

    public static ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }

    public void toggleTheme() {
        darkMode = !darkMode;
    }

    public boolean isDarkMode() {
        return darkMode;
    }

    // Dynamic Theme Colors
    public Color getGradientStart() { return darkMode ? darkGradientStart : lightGradientStart; }
    public Color getGradientEnd() { return darkMode ? darkGradientEnd : lightGradientEnd; }
    public Color getGlassColor() { return darkMode ? darkGlassColor : lightGlassColor; }
    public Color getGlassBorder() { return darkMode ? darkGlassBorder : lightGlassBorder; }
    public Color getTextPrimary() { return darkMode ? darkTextPrimary : lightTextPrimary; }
    public Color getTextSecondary() { return darkMode ? darkTextSecondary : lightTextSecondary; }
    public Color getInputBackground() { return darkMode ? darkInputBackground : lightInputBackground; }

    // Fixed Accent Colors
    public Color getAccentColor() { return accentColor; }
    public Color getAccentHoverColor() { return accentHoverColor; }
    public Color getSuccessColor() { return successColor; }
    public Color getErrorColor() { return errorColor; }
    public Color getWarningColor() { return warningColor; }
    public Color getInfoColor() { return infoColor; }

    // Fonts
    public Font getDisplayFont() { return displayFont; }
    public Font getHeaderFont() { return headerFont; }
    public Font getSubHeaderFont() { return subHeaderFont; }
    public Font getNormalFont() { return normalFont; }
    public Font getBoldFont() { return boldFont; }
}