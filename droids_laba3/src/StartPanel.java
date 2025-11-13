import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {
    private JTextField nameField;
    private JSlider healthSlider;
    private JSlider damageSlider;
    private JSlider armorSlider;
    private JLabel healthLabel;
    private JLabel damageLabel;
    private JLabel armorLabel;
    private JComboBox<String> enemyDifficultyCombo;
    private BattleDroids frame;

    public StartPanel(BattleDroids frame) {
        this.frame = frame;
        setPreferredSize(new Dimension(1200, 700));
        setBackground(new Color(20, 20, 40));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("КАСТОМІЗАЦІЯ ДРОЇДА");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.CYAN);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createVerticalStrut(20));
        add(titleLabel);
        add(Box.createVerticalStrut(20));

        add(createLabeledPanel("Ім'я дроїда:", nameField = new JTextField(15)));
        nameField.setText("Мій дроїд");
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        add(Box.createVerticalStrut(15));

        healthSlider = new JSlider(50, 250, 120);
        healthSlider.setMajorTickSpacing(50);
        healthSlider.setMinorTickSpacing(5);
        healthSlider.setPaintTicks(true);
        healthSlider.setPaintLabels(true);
        healthSlider.setBackground(new Color(40, 40, 60));
        healthSlider.setForeground(Color.WHITE);
        healthSlider.addChangeListener(e -> healthLabel.setText("Здоров'я: " + healthSlider.getValue()));
        healthLabel = new JLabel("Здоров'я: 120");
        healthLabel.setForeground(Color.GREEN);
        healthLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(createSliderPanel("Здоров'я:", healthSlider, healthLabel));
        add(Box.createVerticalStrut(15));

        damageSlider = new JSlider(5, 30, 15);
        damageSlider.setMajorTickSpacing(5);
        damageSlider.setMinorTickSpacing(1);
        damageSlider.setPaintTicks(true);
        damageSlider.setPaintLabels(true);
        damageSlider.setBackground(new Color(40, 40, 60));
        damageSlider.setForeground(Color.WHITE);
        damageSlider.addChangeListener(e -> damageLabel.setText("Урон: " + damageSlider.getValue()));
        damageLabel = new JLabel("Урон: 15");
        damageLabel.setForeground(Color.RED);
        damageLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(createSliderPanel("Урон:", damageSlider, damageLabel));
        add(Box.createVerticalStrut(15));

        armorSlider = new JSlider(0, 15, 4);
        armorSlider.setMajorTickSpacing(3);
        armorSlider.setMinorTickSpacing(1);
        armorSlider.setPaintTicks(true);
        armorSlider.setPaintLabels(true);
        armorSlider.setBackground(new Color(40, 40, 60));
        armorSlider.setForeground(Color.WHITE);
        armorSlider.addChangeListener(e -> armorLabel.setText("Броня: " + armorSlider.getValue()));
        armorLabel = new JLabel("Броня: 4");
        armorLabel.setForeground(Color.YELLOW);
        armorLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(createSliderPanel("Броня:", armorSlider, armorLabel));
        add(Box.createVerticalStrut(20));

        JPanel difficultyPanel = new JPanel();
        difficultyPanel.setBackground(new Color(20, 20, 40));
        JLabel diffLabel = new JLabel("Складність противника:");
        diffLabel.setForeground(Color.WHITE);
        diffLabel.setFont(new Font("Arial", Font.BOLD, 12));
        enemyDifficultyCombo = new JComboBox<>(new String[]{"Легко", "Нормально", "Складно"});
        enemyDifficultyCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        enemyDifficultyCombo.setBackground(new Color(60, 60, 80));
        enemyDifficultyCombo.setForeground(Color.WHITE);
        difficultyPanel.add(diffLabel);
        difficultyPanel.add(enemyDifficultyCombo);
        add(difficultyPanel);
        add(Box.createVerticalStrut(30));

        JButton startButton = new JButton("ПОЧАТИ ГРУ");
        startButton.setFont(new Font("Arial", Font.BOLD, 16));
        startButton.setBackground(new Color(0, 150, 0));
        startButton.setForeground(Color.WHITE);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setPreferredSize(new Dimension(250, 40));
        startButton.addActionListener(e -> startGame());
        add(startButton);
        add(Box.createVerticalStrut(20));

        setFocusable(true);
    }

    private JPanel createLabeledPanel(String label, JTextField field) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(20, 20, 40));
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(lbl);
        panel.add(field);
        return panel;
    }

    private JPanel createSliderPanel(String label, JSlider slider, JLabel valueLabel) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(20, 20, 40));
        panel.setLayout(new BorderLayout(10, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        lbl.setPreferredSize(new Dimension(100, 30));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 12));
        valueLabel.setPreferredSize(new Dimension(100, 30));

        panel.add(lbl, BorderLayout.WEST);
        panel.add(slider, BorderLayout.CENTER);
        panel.add(valueLabel, BorderLayout.EAST);

        return panel;
    }

    private void startGame() {
        String name = nameField.getText().isEmpty() ? "Мій дроїд" : nameField.getText();
        Droid playerDroid = new Droid(name, healthSlider.getValue(), damageSlider.getValue(), armorSlider.getValue());

        Droid enemyDroid;
        int difficulty = enemyDifficultyCombo.getSelectedIndex();
        switch(difficulty) {
            case 0:
                enemyDroid = new Droid("Дроїд противника", 100, 15, 5);
                break;
            case 1:
                enemyDroid = new Droid("Дроїд противника", 150, 30, 10);
                break;
            case 2:
                enemyDroid = new Droid("Дроїд противника", 200, 45, 15);
                break;
            default:
                enemyDroid = new Droid("Дроїд противника", 100, 12, 4);
        }

        frame.startGame(playerDroid, enemyDroid);
    }
}