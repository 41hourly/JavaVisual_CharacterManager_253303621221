import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        // Data awal (5 karakter -> total level 24, rata-rata 4,80)
        manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5));
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 3));
        manager.addCharacter(new Character("Athena", CharacterType.ARCHER, 4));
        manager.addCharacter(new Character("Valeera", CharacterType.WARRIOR, 5));
        manager.addCharacter(new Character("Malganis", CharacterType.HEALER, 7));

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);

            // Opsional: aktifkan blok di bawah ini untuk bukti screenshot "sesudah perubahan"
            // (pastikan kamu sudah ambil screenshot kondisi awal 4,80 terlebih dahulu).
            /*
            Timer timer = new Timer(3000, e -> {
                Character arjuna = manager.findByName("Arjuna").stream().findFirst().orElse(null);
                if (arjuna != null) {
                    manager.setCharacterLevel(arjuna.getId(), 9);
                }
                manager.addCharacter(new Character("Sylas", CharacterType.MAGE, 6));
                window.refreshView();
            });
            timer.setRepeats(false);
            timer.start();
            */
        });
    }
}