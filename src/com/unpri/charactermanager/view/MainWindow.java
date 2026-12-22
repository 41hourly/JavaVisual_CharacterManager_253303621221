package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.List;
import java.util.Locale;

public class MainWindow extends JFrame {

    private final CharacterManager manager;
    private final JPanel listPanel = new JPanel();
    private final JLabel averageLabel = new JLabel();

    private JPanel rootPanel;
    private JPanel northContainer;
    private JPanel statsPanel;
    private JPanel statsContainer;
    private JPanel southContainer;
    private JPanel cardsGridPanel;
    private JLabel statusLeftLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;
        initComponents();
    }

    private void initComponents() {
        setTitle("Character Manager - Sprint #3 (Mini-Challenge)");
        setSize(540, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBackground(AppTheme.BG_MAIN);
        rootPanel.setBorder(AppTheme.CARD_BORDER);

        // NORTH: Header + Panel Statistik Tambahan (GridLayout 2x2)
        northContainer = new JPanel(new BorderLayout(8, 8));
        northContainer.setBackground(AppTheme.BG_MAIN);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(AppTheme.BG_MAIN);
        headerPanel.setBorder(AppTheme.CARD_BORDER);

        JLabel titleLabel = new JLabel("CHARACTER MANAGER — ROSTER", SwingConstants.LEFT);
        titleLabel.setFont(AppTheme.FONT_TITLE);
        titleLabel.setForeground(AppTheme.GOLD);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        statsPanel = buildStatsPanel();
        statsContainer = new JPanel(new BorderLayout());
        statsContainer.setBackground(AppTheme.BG_MAIN);
        statsContainer.add(statsPanel, BorderLayout.CENTER);

        northContainer.add(headerPanel, BorderLayout.NORTH);
        northContainer.add(statsContainer, BorderLayout.CENTER);
        rootPanel.add(northContainer, BorderLayout.NORTH);

        // CENTER: Daftar Kartu Karakter di dalam JScrollPane
        cardsGridPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        cardsGridPanel.setBackground(AppTheme.BG_MAIN);

        listPanel.setLayout(new BorderLayout());
        listPanel.setBackground(AppTheme.BG_MAIN);
        listPanel.setBorder(AppTheme.CARD_BORDER);
        listPanel.add(cardsGridPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setPreferredSize(new Dimension(560, 400));
        scrollPane.getViewport().setBackground(AppTheme.BG_MAIN);
        scrollPane.setBorder(BorderFactory.createLineBorder(AppTheme.TEXT_MAIN, 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        rootPanel.add(scrollPane, BorderLayout.CENTER);

        // EAST: Legenda (BoxLayout Y_AXIS dari CharacterType.values() + Strut + Glue)
        JPanel legendPanel = new JPanel();
        legendPanel.setLayout(new BoxLayout(legendPanel, BoxLayout.Y_AXIS));
        legendPanel.setBackground(AppTheme.BG_MAIN);
        legendPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.GOLD, 1),
                AppTheme.CARD_BORDER
        ));

        JLabel legendTitle = new JLabel("LEGENDA ROLE", SwingConstants.CENTER);
        legendTitle.setFont(AppTheme.FONT_BODY);
        legendTitle.setForeground(AppTheme.GOLD);
        legendTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        legendPanel.add(legendTitle);
        legendPanel.add(Box.createVerticalStrut(10));

        for (CharacterType type : CharacterType.values()) {
            JPanel itemRow = new JPanel(new BorderLayout(8, 0));
            itemRow.setBackground(AppTheme.BG_MAIN);
            itemRow.setBorder(AppTheme.borderFor(type));
            itemRow.setMinimumSize(new Dimension(260, 82));
            itemRow.setPreferredSize(new Dimension(270, 85));
            itemRow.setMaximumSize(new Dimension(280, 90));

            JPanel colorBadge = new JPanel();
            colorBadge.setBackground(AppTheme.colorFor(type));
            colorBadge.setPreferredSize(new Dimension(14, 14));

            JLabel roleLabel = new JLabel("<html><b>" + type.name() + "</b><br/>"
                    + AppTheme.describe(type) + "</html>");
            roleLabel.setFont(AppTheme.FONT_MONO);
            roleLabel.setForeground(AppTheme.TEXT_MAIN);

            itemRow.add(colorBadge, BorderLayout.WEST);
            itemRow.add(roleLabel, BorderLayout.CENTER);

            legendPanel.add(itemRow);
            legendPanel.add(Box.createVerticalStrut(8));
        }

        legendPanel.add(Box.createVerticalGlue());
        rootPanel.add(legendPanel, BorderLayout.EAST);

        // SOUTH: Bar Status v0.6
        southContainer = new JPanel(new BorderLayout());
        southContainer.setBackground(AppTheme.BG_MAIN);

        JPanel statusBarPanel = new JPanel(new BorderLayout());
        statusBarPanel.setBackground(AppTheme.BG_MAIN);
        statusBarPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, AppTheme.TEXT_MAIN),
                AppTheme.CARD_BORDER
        ));

        statusLeftLabel = new JLabel();
        statusLeftLabel.setFont(AppTheme.FONT_MONO);
        statusLeftLabel.setForeground(AppTheme.TEXT_MAIN);

        averageLabel.setFont(AppTheme.FONT_MONO);
        averageLabel.setForeground(AppTheme.TEXT_MAIN);

        JLabel statusRightLabel = new JLabel("v0.5");
        statusRightLabel.setFont(AppTheme.FONT_MONO);
        statusRightLabel.setForeground(AppTheme.GOLD);

        statusBarPanel.add(statusLeftLabel, BorderLayout.WEST);
        statusBarPanel.add(averageLabel, BorderLayout.CENTER);
        statusBarPanel.add(statusRightLabel, BorderLayout.EAST);

        southContainer.add(statusBarPanel, BorderLayout.SOUTH);
        rootPanel.add(southContainer, BorderLayout.SOUTH);

        setContentPane(rootPanel);
        refreshView();
        pack();
        setLocationRelativeTo(null);
    }

    private void populateCards() {
        cardsGridPanel.removeAll();
        for (Character character : manager.getAllCharacters()) {
            cardsGridPanel.add(createCharacterCard(character));
        }
    }

    public void refreshView() {
        populateCards();
        cardsGridPanel.revalidate();
        cardsGridPanel.repaint();

        statsContainer.removeAll();
        statsContainer.add(buildStatsPanel(), BorderLayout.CENTER);
        statsContainer.revalidate();
        statsContainer.repaint();

        statusLeftLabel.setText("Total Karakter: " + manager.getAllCharacters().size() + " | Form Input Aktif");

        List<Character> characters = manager.getAllCharacters();
        if (characters.isEmpty()) {
            averageLabel.setText("Rata-rata Level: 0");
        } else {
            double averageLevel = characters.stream()
                    .mapToInt(Character::getLevel)
                    .average()
                    .orElse(0);
            averageLabel.setText(String.format(Locale.ROOT, "Rata-rata Level: %.1f", averageLevel));
        }
    }

    public void refreshList() {
        refreshView();
    }

    private JPanel buildStatsPanel() {
        List<Character> list = manager.getAllCharacters();
        int total = list.size();
        int highLevelCount = 0;
        int totalHp = 0;
        int totalAtk = 0;

        for (Character c : list) {
            if (c.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {
                highLevelCount++;
            }
            totalHp += c.getHitPoints();
            totalAtk += c.getAttackPower();
        }

        JPanel statsGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        statsGrid.setBackground(AppTheme.BG_MAIN);
        statsGrid.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.TEXT_MAIN, 1),
                AppTheme.CARD_BORDER
        ));

        statsGrid.add(createStatLabel("Total Karakter: " + total));
        statsGrid.add(createStatLabel("Level >= " + AppTheme.HIGH_LEVEL_THRESHOLD + ": " + highLevelCount));
        statsGrid.add(createStatLabel("Total HP: " + totalHp));
        statsGrid.add(createStatLabel("Total ATK: " + totalAtk));

        return statsGrid;
    }

    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.FONT_MONO);
        label.setForeground(AppTheme.TEXT_LIGHT);
        return label;
    }

    private JPanel createCharacterCard(Character c) {
        JPanel card = new JPanel(new BorderLayout(4, 4));
        card.setBackground(AppTheme.BG_MAIN);
        card.setBorder(AppTheme.borderFor(c.getType()));

        String badge = (c.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) ? " ★" : "";
        JLabel nameLabel = new JLabel("#" + c.getId() + " " + c.getName() + badge);
        nameLabel.setFont(AppTheme.FONT_BODY);
        nameLabel.setForeground(c.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD
                ? AppTheme.GOLD
                : AppTheme.TEXT_LIGHT);

        JLabel roleLabel = new JLabel(c.getType().name() + " · Lv." + c.getLevel());
        roleLabel.setFont(AppTheme.FONT_MONO);
        roleLabel.setForeground(AppTheme.colorFor(c.getType()));

        JLabel statsLabel = new JLabel(
                "HP: " + c.getHitPoints() + " | ATK: " + c.getAttackPower() + " | Mana: " + c.getMana()
        );
        statsLabel.setFont(AppTheme.FONT_MONO);
        statsLabel.setForeground(AppTheme.TEXT_MAIN);

        card.add(nameLabel, BorderLayout.NORTH);
        card.add(roleLabel, BorderLayout.CENTER);
        card.add(statsLabel, BorderLayout.SOUTH);

        return card;
    }
}