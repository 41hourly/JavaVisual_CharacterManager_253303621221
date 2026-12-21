package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.Locale;

public class MainWindow extends JFrame {

    private final CharacterManager manager;
    private final JPanel listPanel = new JPanel();
    private final JLabel averageLabel = new JLabel();

    public MainWindow(CharacterManager manager) {
        this.manager = manager;
        initComponents();
        refreshView();
    }

    private void initComponents() {
        setTitle("Character Manager - Sprint #3 (Mini-Challenge)");
        setSize(540, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout(0, 10));
        rootPanel.setBackground(Color.WHITE);
        rootPanel.setBorder(new EmptyBorder(18, 28, 18, 28));

        // Header
        JLabel titleLabel = new JLabel("=== Daftar Karakter Game ===", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        rootPanel.add(titleLabel, BorderLayout.NORTH);

        // Daftar karakter dinamis (hasil loop)
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(Color.WHITE);
        listPanel.setBorder(new EmptyBorder(14, 70, 14, 20));

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(Color.WHITE);
        centerWrapper.add(listPanel, BorderLayout.CENTER);

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(90, 115, 195));
        centerWrapper.add(separator, BorderLayout.SOUTH);

        rootPanel.add(centerWrapper, BorderLayout.CENTER);

        // Footer statistik
        averageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        averageLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        averageLabel.setBorder(new EmptyBorder(8, 0, 4, 0));
        rootPanel.add(averageLabel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
    }

    public void refreshView() {
        listPanel.removeAll();

        List<Character> characters = manager.getAllCharacters();
        for (Character c : characters) {
            String line = String.format(
                "• %s (%s) - Lv. %d (HP: %d)",
                c.getName(),
                c.getType(),
                c.getLevel(),
                c.getHitPoints()
            );
            JLabel rowLabel = new JLabel(line);
            rowLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
            rowLabel.setBorder(new EmptyBorder(2, 0, 2, 0));
            listPanel.add(rowLabel);
        }

        double avg = manager.getAverageLevel();
        String formattedAvg = String.format(Locale.forLanguageTag("id-ID"), "%.2f", avg);
        averageLabel.setText("Rata-rata Level Karakter: " + formattedAvg);

        listPanel.revalidate();
        listPanel.repaint();
    }
}