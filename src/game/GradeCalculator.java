package game;

import ui.GlassPanel;
import ui.GradientPanel;
import ui.RoundedButton;
import ui.RoundedTextField;
import utils.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * GradeMaster2026 Core Logic and Dashboard.
 * Implements dynamic UI generation, rigorous validation, and aesthetic reporting.
 * Now supports dynamically adding subjects at any time from the dashboard.
 */
public class GradeCalculator extends GradientPanel {

    private final CardLayout cardLayout;
    private final JPanel mainCardPanel;

    // View 1 Components: Setup
    private RoundedTextField subjectsCountField;

    // View 2 Components: Calculator & Results
    private JPanel dynamicSubjectsPanel;
    private JScrollPane scrollPane;
    private final List<SubjectRow> subjectRows = new ArrayList<>();

    // Result Displays
    private JLabel totalMarksValue;
    private JLabel averageValue;
    private JLabel gradeValue;
    private JLabel passFailValue;
    private JLabel highestValue;
    private JLabel lowestValue;
    private JProgressBar percentageBar;

    public GradeCalculator() {
        super();
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        mainCardPanel = new JPanel(cardLayout);
        mainCardPanel.setOpaque(false);

        mainCardPanel.add(createSetupView(), "SETUP_VIEW");
        mainCardPanel.add(createDashboardView(), "DASHBOARD_VIEW");

        add(createHeader(), BorderLayout.NORTH);
        add(mainCardPanel, BorderLayout.CENTER);

        cardLayout.show(mainCardPanel, "SETUP_VIEW");
    }

    /**
     * Builds the Top Header with Title and Theme Toggle.
     */
    private JPanel createHeader() {
        GlassPanel header = new GlassPanel(0, false);
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(15, 30, 15, 30));

        // Clean Text Title (Removed Emoji)
        JLabel title = new JLabel("GradeMaster 2026");
        title.setFont(ThemeManager.getInstance().getHeaderFont());
        title.setForeground(ThemeManager.getInstance().getTextPrimary());

        // Clean Text Button (Removed Emoji)
        RoundedButton themeBtn = new RoundedButton("Toggle Theme",
                new Color(71, 85, 105), new Color(100, 116, 139));
        themeBtn.addActionListener(e -> toggleTheme());
        themeBtn.setPreferredSize(new Dimension(150, 40));

        header.add(title, BorderLayout.WEST);
        header.add(themeBtn, BorderLayout.EAST);

        return header;
    }

    /**
     * Builds View 1: Setup Screen (Ask for number of subjects).
     */
    private JPanel createSetupView() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        GlassPanel card = new GlassPanel(25);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(50, 60, 50, 60));
        card.setPreferredSize(new Dimension(500, 350));

        // Clean Text Icon instead of Emoji
        JLabel iconLabel = new JLabel("A+", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 56));
        iconLabel.setForeground(ThemeManager.getInstance().getAccentColor());
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Welcome to GradeMaster");
        title.setFont(ThemeManager.getInstance().getHeaderFont());
        title.setForeground(ThemeManager.getInstance().getTextPrimary());
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Enter the total number of subjects to begin.");
        subtitle.setFont(ThemeManager.getInstance().getNormalFont());
        subtitle.setForeground(ThemeManager.getInstance().getTextSecondary());
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        subjectsCountField = new RoundedTextField(15, "e.g., 5");
        subjectsCountField.setHorizontalAlignment(JTextField.CENTER);
        subjectsCountField.setMaximumSize(new Dimension(200, 50));
        subjectsCountField.setAlignmentX(Component.CENTER_ALIGNMENT);
        subjectsCountField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    processSetup();
                }
            }
        });

        RoundedButton startBtn = new RoundedButton("Start Calculator");
        startBtn.setMaximumSize(new Dimension(200, 45));
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        startBtn.addActionListener(e -> processSetup());

        card.add(iconLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(subtitle);
        card.add(Box.createRigidArea(new Dimension(0, 30)));
        card.add(subjectsCountField);
        card.add(Box.createRigidArea(new Dimension(0, 20)));
        card.add(startBtn);

        wrapper.add(card);
        return wrapper;
    }

    /**
     * Builds View 2: Dashboard with dynamic inputs and side-by-side results.
     */
    private JPanel createDashboardView() {
        JPanel wrapper = new JPanel(new BorderLayout(20, 20));
        wrapper.setOpaque(false);
        wrapper.setBorder(new EmptyBorder(20, 30, 30, 30));

        // LEFT: Input Area
        GlassPanel inputCard = new GlassPanel(20);
        inputCard.setLayout(new BorderLayout());
        inputCard.setBorder(new EmptyBorder(20, 20, 20, 20));
        inputCard.setPreferredSize(new Dimension(550, 0));

        JLabel inputTitle = new JLabel("Enter Subject Names & Marks (0 - 100)");
        inputTitle.setFont(ThemeManager.getInstance().getSubHeaderFont());
        inputTitle.setForeground(ThemeManager.getInstance().getTextPrimary());
        inputCard.add(inputTitle, BorderLayout.NORTH);

        dynamicSubjectsPanel = new JPanel();
        dynamicSubjectsPanel.setLayout(new BoxLayout(dynamicSubjectsPanel, BoxLayout.Y_AXIS));
        dynamicSubjectsPanel.setOpaque(false);

        scrollPane = new JScrollPane(dynamicSubjectsPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        styleScrollPane(scrollPane);

        inputCard.add(scrollPane, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        btnPanel.setOpaque(false);

        RoundedButton addSubjBtn = new RoundedButton("+ Add Subject", ThemeManager.getInstance().getInfoColor(), ThemeManager.getInstance().getInfoColor().darker());
        addSubjBtn.setPreferredSize(new Dimension(140, 45));
        addSubjBtn.addActionListener(e -> addNewSubjectRow());

        RoundedButton calcBtn = new RoundedButton("Calculate");
        calcBtn.setPreferredSize(new Dimension(160, 45));
        calcBtn.addActionListener(e -> calculateResults());

        RoundedButton resetBtn = new RoundedButton("Reset",
                ThemeManager.getInstance().getErrorColor(), ThemeManager.getInstance().getErrorColor().brighter());
        resetBtn.setPreferredSize(new Dimension(100, 45));
        resetBtn.addActionListener(e -> resetDashboard());

        btnPanel.add(addSubjBtn);
        btnPanel.add(calcBtn);
        btnPanel.add(resetBtn);
        inputCard.add(btnPanel, BorderLayout.SOUTH);

        // RIGHT: Results Area
        GlassPanel resultsCard = new GlassPanel(20);
        resultsCard.setLayout(new BoxLayout(resultsCard, BoxLayout.Y_AXIS));
        resultsCard.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel resultsTitle = new JLabel("Performance Overview");
        resultsTitle.setFont(ThemeManager.getInstance().getHeaderFont());
        resultsTitle.setForeground(ThemeManager.getInstance().getTextPrimary());
        resultsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        percentageBar = new JProgressBar(0, 100);
        percentageBar.setStringPainted(true);
        percentageBar.setFont(ThemeManager.getInstance().getBoldFont());
        percentageBar.setForeground(ThemeManager.getInstance().getSuccessColor());
        percentageBar.setBackground(ThemeManager.getInstance().getGlassBorder());
        percentageBar.setBorderPainted(false);
        percentageBar.setPreferredSize(new Dimension(300, 30));
        percentageBar.setMaximumSize(new Dimension(400, 30));
        percentageBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel statsGrid = new JPanel(new GridLayout(3, 2, 20, 20));
        statsGrid.setOpaque(false);
        statsGrid.setMaximumSize(new Dimension(500, 250));

        totalMarksValue = createStatBox(statsGrid, "Total Marks", "0 / 0", ThemeManager.getInstance().getInfoColor());
        averageValue = createStatBox(statsGrid, "Average %", "0.0%", ThemeManager.getInstance().getTextPrimary());
        gradeValue = createStatBox(statsGrid, "Final Grade", "-", ThemeManager.getInstance().getAccentColor());
        passFailValue = createStatBox(statsGrid, "Status", "-", ThemeManager.getInstance().getTextPrimary());
        highestValue = createStatBox(statsGrid, "Highest Marks", "0", ThemeManager.getInstance().getSuccessColor());
        lowestValue = createStatBox(statsGrid, "Lowest Marks", "0", ThemeManager.getInstance().getErrorColor());

        resultsCard.add(resultsTitle);
        resultsCard.add(Box.createRigidArea(new Dimension(0, 30)));
        resultsCard.add(percentageBar);
        resultsCard.add(Box.createRigidArea(new Dimension(0, 40)));
        resultsCard.add(statsGrid);
        resultsCard.add(Box.createVerticalGlue());

        wrapper.add(inputCard, BorderLayout.WEST);
        wrapper.add(resultsCard, BorderLayout.CENTER);

        return wrapper;
    }

    private JLabel createStatBox(JPanel parent, String title, String initialValue, Color valueColor) {
        GlassPanel box = new GlassPanel(15, false);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(ThemeManager.getInstance().getNormalFont());
        titleLbl.setForeground(ThemeManager.getInstance().getTextSecondary());
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valueLbl = new JLabel(initialValue);
        valueLbl.setFont(ThemeManager.getInstance().getHeaderFont());
        valueLbl.setForeground(valueColor);
        valueLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(titleLbl);
        box.add(Box.createRigidArea(new Dimension(0, 5)));
        box.add(valueLbl);
        parent.add(box);

        return valueLbl;
    }

    private void styleScrollPane(JScrollPane scrollPane) {
        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = ThemeManager.getInstance().getGlassBorder();
                this.trackColor = new Color(0, 0, 0, 0);
            }
            @Override
            protected JButton createDecreaseButton(int orientation) { return createZeroButton(); }
            @Override
            protected JButton createIncreaseButton(int orientation) { return createZeroButton(); }
            private JButton createZeroButton() {
                JButton jbutton = new JButton();
                jbutton.setPreferredSize(new Dimension(0, 0));
                jbutton.setMinimumSize(new Dimension(0, 0));
                jbutton.setMaximumSize(new Dimension(0, 0));
                return jbutton;
            }
        });
        scrollPane.getVerticalScrollBar().setOpaque(false);
    }

    /**
     * Logic: Transitions from Setup to Dashboard, generates fields dynamically.
     */
    private void processSetup() {
        String input = subjectsCountField.getText().trim();
        try {
            int count = Integer.parseInt(input);
            if (count <= 0 || count > 50) {
                showError("Please enter a valid number of subjects (1 - 50).");
                return;
            }

            generateSubjectFields(count);
            cardLayout.show(mainCardPanel, "DASHBOARD_VIEW");

        } catch (NumberFormatException ex) {
            showError("Invalid input! Please enter numeric values only.");
        }
    }

    private void generateSubjectFields(int count) {
        dynamicSubjectsPanel.removeAll();
        subjectRows.clear();

        for (int i = 0; i < count; i++) {
            addNewSubjectRow();
        }
    }

    /**
     * Dynamically adds a new Subject Input Row to the UI.
     */
    private void addNewSubjectRow() {
        int index = subjectRows.size() + 1;
        JPanel row = new JPanel(new BorderLayout(15, 0));
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel subLabel = new JLabel("Subject " + index + ":");
        subLabel.setFont(ThemeManager.getInstance().getBoldFont());
        subLabel.setForeground(ThemeManager.getInstance().getTextPrimary());
        subLabel.setPreferredSize(new Dimension(80, 40));

        JPanel fieldsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        fieldsPanel.setOpaque(false);

        RoundedTextField nameField = new RoundedTextField(15, "Subject Name");
        RoundedTextField marksField = new RoundedTextField(10, "Marks (0-100)");

        fieldsPanel.add(nameField);
        fieldsPanel.add(marksField);

        row.add(subLabel, BorderLayout.WEST);
        row.add(fieldsPanel, BorderLayout.CENTER);

        dynamicSubjectsPanel.add(row);
        subjectRows.add(new SubjectRow(nameField, marksField));

        dynamicSubjectsPanel.revalidate();
        dynamicSubjectsPanel.repaint();

        // Auto-scroll to bottom when new subject is added
        SwingUtilities.invokeLater(() -> {
            JScrollBar vertical = scrollPane.getVerticalScrollBar();
            vertical.setValue(vertical.getMaximum());
        });
    }

    /**
     * Logic: Core Grade Calculator Engine. Validates, computes, and updates UI.
     */
    private void calculateResults() {
        int totalMarks = 0;
        int highest = -1;
        int lowest = 101;
        String highestSubjName = "";
        String lowestSubjName = "";

        int subjectsCount = subjectRows.size();
        if (subjectsCount == 0) {
            showError("Please add at least one subject.");
            return;
        }

        int maxPossibleMarks = subjectsCount * 100;
        boolean hasFailedSubject = false;

        for (int i = 0; i < subjectsCount; i++) {
            SubjectRow row = subjectRows.get(i);
            String name = row.nameField.getText().trim();
            String marksText = row.marksField.getText().trim();

            if (name.isEmpty()) {
                showError("Please enter a name for Subject " + (i + 1) + ".");
                return;
            }

            if (marksText.isEmpty()) {
                showError("Marks for '" + name + "' cannot be empty.");
                return;
            }

            try {
                int marks = Integer.parseInt(marksText);
                if (marks < 0 || marks > 100) {
                    showError("Marks for '" + name + "' must be between 0 and 100.");
                    return;
                }

                totalMarks += marks;

                if (marks > highest) {
                    highest = marks;
                    highestSubjName = name;
                }

                if (marks < lowest) {
                    lowest = marks;
                    lowestSubjName = name;
                }

                if (marks < 35) {
                    hasFailedSubject = true; // Sub-rule: Individual subject fail threshold
                }

            } catch (NumberFormatException ex) {
                showError("Invalid numeric input in '" + name + "'.");
                return;
            }
        }

        double averagePercentage = (double) totalMarks / subjectsCount;
        String grade = calculateGrade(averagePercentage);

        // Update UI
        totalMarksValue.setText(totalMarks + " / " + maxPossibleMarks);
        averageValue.setText(String.format("%.2f %%", averagePercentage));
        gradeValue.setText(grade);

        highestValue.setText(highest + " (" + highestSubjName + ")");
        lowestValue.setText(lowest + " (" + lowestSubjName + ")");

        percentageBar.setValue((int) averagePercentage);
        percentageBar.setString(String.format("%.1f%%", averagePercentage));

        if (hasFailedSubject || averagePercentage < 50) {
            passFailValue.setText("FAIL");
            passFailValue.setForeground(ThemeManager.getInstance().getErrorColor());
            gradeValue.setForeground(ThemeManager.getInstance().getErrorColor());
        } else {
            passFailValue.setText("PASS");
            passFailValue.setForeground(ThemeManager.getInstance().getSuccessColor());
            gradeValue.setForeground(ThemeManager.getInstance().getAccentColor());
        }
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }

    private void resetDashboard() {
        subjectsCountField.setText("");
        totalMarksValue.setText("0 / 0");
        averageValue.setText("0.0%");
        gradeValue.setText("-");
        passFailValue.setText("-");
        passFailValue.setForeground(ThemeManager.getInstance().getTextPrimary());
        gradeValue.setForeground(ThemeManager.getInstance().getAccentColor());
        highestValue.setText("0");
        lowestValue.setText("0");
        percentageBar.setValue(0);
        percentageBar.setString("0%");

        cardLayout.show(mainCardPanel, "SETUP_VIEW");
    }

    private void showError(String message) {
        UIManager.put("OptionPane.background", ThemeManager.getInstance().getGradientStart());
        UIManager.put("Panel.background", ThemeManager.getInstance().getGradientStart());
        UIManager.put("OptionPane.messageForeground", ThemeManager.getInstance().getTextPrimary());

        JOptionPane.showMessageDialog(this,
                message,
                "Input Error",
                JOptionPane.ERROR_MESSAGE);
    }

    private void toggleTheme() {
        ThemeManager.getInstance().toggleTheme();
        SwingUtilities.updateComponentTreeUI(SwingUtilities.getWindowAncestor(this));

        // Force refresh custom colors
        percentageBar.setForeground(ThemeManager.getInstance().getSuccessColor());
        percentageBar.setBackground(ThemeManager.getInstance().getGlassBorder());
        repaint();
    }

    /**
     * Inner helper class to neatly bundle Subject Name & Marks TextFields.
     */
    private static class SubjectRow {
        final RoundedTextField nameField;
        final RoundedTextField marksField;

        public SubjectRow(RoundedTextField nameField, RoundedTextField marksField) {
            this.nameField = nameField;
            this.marksField = marksField;
        }
    }
}