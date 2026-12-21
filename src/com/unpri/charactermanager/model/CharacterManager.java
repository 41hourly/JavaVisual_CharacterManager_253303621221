package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola koleksi objek {@link Character} beserta operasi pencarian,
 * pembaruan atribut, penghapusan, dan statistik dasar.
 */
public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();
    private int nextId = 1;

    /**
     * Menambah karakter baru setelah memastikan tidak null dan namanya tidak duplikat.
     *
     * @param character objek karakter yang akan ditambahkan
     * @return karakter yang berhasil disimpan
     */
    public Character addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }
        if (character.getName() != null && !findByName(character.getName()).isEmpty()) {
            throw new IllegalArgumentException("Nama karakter sudah terdaftar: " + character.getName());
        }
        if (character.getId() == 0) {
            character.setId(nextId++);
        } else if (character.getId() >= nextId) {
            nextId = character.getId() + 1;
        }
        characters.add(character);
        return character;
    }

    /**
     * Mencari karakter berdasarkan ID.
     *
     * @param id ID karakter
     * @return karakter yang cocok, atau {@code null} jika tidak ditemukan
     */
    public Character findById(int id) {
        for (Character c : characters) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    /**
     * Mencari karakter berdasarkan nama (tidak sensitif huruf besar/kecil).
     *
     * @param name nama karakter yang dicari
     * @return daftar karakter yang cocok
     */
    public List<Character> findByName(String name) {
        List<Character> results = new ArrayList<>();
        if (name == null || name.trim().isEmpty()) {
            return results;
        }
        String target = name.trim();
        for (Character c : characters) {
            if (c.getName() != null && c.getName().equalsIgnoreCase(target)) {
                results.add(c);
            }
        }
        return results;
    }

    /**
     * Mencari karakter berdasarkan tipe/role.
     *
     * @param type tipe karakter
     * @return daftar karakter dengan tipe yang sesuai
     */
    public List<Character> findByType(CharacterType type) {
        List<Character> results = new ArrayList<>();
        if (type == null) {
            return results;
        }
        for (Character c : characters) {
            if (c.getType() == type) {
                results.add(c);
            }
        }
        return results;
    }

    /**
     * Mengambil salinan daftar seluruh karakter agar list internal tetap aman.
     *
     * @return salinan list karakter
     */
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Mengambil jumlah total karakter yang terdaftar.
     *
     * @return jumlah karakter
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Menghitung rata-rata level karakter; mengembalikan {@code 0.0} jika kosong.
     *
     * @return rata-rata level
     */
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }
        int totalLevel = 0;
        for (Character c : characters) {
            totalLevel += c.getLevel();
        }
        return (double) totalLevel / characters.size();
    }

    /**
     * Mencari karakter dengan nilai attackPower terbesar.
     *
     * @return karakter terkuat, atau {@code null} jika daftar kosong
     */
    public Character findStrongest() {
        if (characters.isEmpty()) {
            return null;
        }
        Character strongest = characters.get(0);
        for (int i = 1; i < characters.size(); i++) {
            Character current = characters.get(i);
            if (current.getAttackPower() > strongest.getAttackPower()) {
                strongest = current;
            }
        }
        return strongest;
    }

    /**
     * Mengubah level karakter berdasarkan ID.
     *
     * @param id ID karakter
     * @param newLevel level baru
     * @return {@code true} jika berhasil diubah, {@code false} jika ID tidak ditemukan
     */
    public boolean setCharacterLevel(int id, int newLevel) {
        Character target = findById(id);
        if (target == null) {
            return false;
        }
        target.setLevel(newLevel);
        return true;
    }

    /**
     * Mengubah mana karakter berdasarkan ID.
     *
     * @param id ID karakter
     * @param newMana nilai mana baru
     * @return {@code true} jika berhasil diubah, {@code false} jika ID tidak ditemukan
     */
    public boolean setCharacterMana(int id, int newMana) {
        Character target = findById(id);
        if (target == null) {
            return false;
        }
        target.setMana(newMana);
        return true;
    }

    /**
     * Menghapus karakter berdasarkan ID.
     *
     * @param id ID karakter
     * @return {@code true} jika berhasil dihapus, {@code false} jika tidak ditemukan
     */
    public boolean removeCharacter(int id) {
        Character target = findById(id);
        if (target == null) {
            return false;
        }
        return characters.remove(target);
    }

    /**
     * Menampilkan seluruh karakter ke konsol.
     */
    public void printAllCharacters() {
        if (characters.isEmpty()) {
            System.out.println("Belum ada karakter yang terdaftar.");
            return;
        }
        for (Character c : characters) {
            System.out.println(c);
        }
    }
}