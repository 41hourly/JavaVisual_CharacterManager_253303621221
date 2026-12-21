package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

public final class AppTheme {

    public static final int HIGH_LEVEL_THRESHOLD = 5;

    public static final Color BG_MAIN      = Color.decode("#13131f");
    public static final Color TEXT_MAIN    = Color.decode("#dfe6e9");
    public static final Color TEXT_LIGHT   = Color.WHITE;
    public static final Color GOLD         = Color.decode("#fdcb6e");
    public static final Color SUCCESS_GREEN = Color.decode("#00b894");
    public static final Color ERROR_RED    = Color.decode("#d63031");

    public static final Color ERROR_RED     = new Color(235, 87, 87);
    public static final Color SUCCESS_GREEN = new Color(72, 199, 142);

    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 22);
    public static final Font FONT_BODY  = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_MONO  = new Font("Monospaced", Font.PLAIN, 13);

    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(8, 12, 8, 12);

    public static final Border INPUT_BORDER_DEFAULT = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#636e72"), 1),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
    );
    public static final Border INPUT_BORDER_ERROR = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ERROR_RED, 2),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
    );

    public static final Border BORDER_WARRIOR = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#ff7675"), 2), CARD_BORDER);
    public static final Border BORDER_MAGE = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#74b9ff"), 2), CARD_BORDER);
    public static final Border BORDER_ARCHER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#55efc4"), 2), CARD_BORDER);
    public static final Border BORDER_HEALER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#a29bfe"), 2), CARD_BORDER);

    public static final Border INPUT_BORDER_DEFAULT = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(TEXT_MAIN, 1),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)
    );

    public static final Border INPUT_BORDER_ERROR = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ERROR_RED, 2),
            BorderFactory.createEmptyBorder(5, 7, 5, 7)
    );

    private AppTheme() { }

    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return Color.GRAY;
        }
        switch (type) {
            case WARRIOR: return Color.decode("#d63031");
            case MAGE:    return Color.decode("#0984e3");
            case ARCHER:  return Color.decode("#00b894");
            case HEALER:  return Color.decode("#a29bfe");
            default:      return Color.GRAY;
        }
    }

    public static Border borderFor(CharacterType type) {
        if (type == null) {
            return CARD_BORDER;
        }
        switch (type) {
            case WARRIOR: return BORDER_WARRIOR;
            case MAGE:    return BORDER_MAGE;
            case ARCHER:  return BORDER_ARCHER;
            case HEALER:  return BORDER_HEALER;
            default:      return CARD_BORDER;
        }
    }

    public static String describe(CharacterType type) {
        if (type == null) {
            return "Role belum terdaftar";
        }
        switch (type) {
            case WARRIOR: return "Warrior: Jarak dekat, HP tinggi, pertahanan kuat.";
            case MAGE:    return "Mage: Serangan sihir area, HP rendah, burst damage.";
            case ARCHER:  return "Archer: Jarak jauh, kecepatan tinggi, serangan seimbang.";
            case HEALER:  return "Healer: Penyembuh tim, dukungan pemulihan, pertahanan terjaga.";
            default:      return "Role belum terdaftar";
        }
    }
}