package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola koleksi objek {@link Character} beserta operasi pencarian,
 * pembaruan atribut, penghapusan, dan statistik dasar.
 */
public class CharacterManager {

    public static final int MAX_ROSTER_SIZE = 20;
    private final List<Character> characters = new ArrayList<>();
    private int nextId = 1;

    public Character addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }
        if (characters.size() >= MAX_ROSTER_SIZE) {
            throw new IllegalStateException("Kapasitas roster sudah mencapai batas maksimum (" + MAX_ROSTER_SIZE + ").");
        }
        if (character.getId() == 0) {
            character.setId(nextId++);
        } else if (character.getId() >= nextId) {
            nextId = character.getId() + 1;
        }
        characters.add(character);
        return character;
    }

    public Character findById(int id) {
        for (Character c : characters) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public List<Character> findByName(String name) {
        List<Character> results = new ArrayList<>();
        if (name == null || name.isBlank()) {
            return results;
        }
        for (Character c : characters) {
            if (c.getName() != null && c.getName().equalsIgnoreCase(name.trim())) {
                results.add(c);
            }
        }
        return results;
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public boolean setCharacterLevel(int id, int newLevel) {
        Character target = findById(id);
        if (target == null) {
            return false;
        }
        target.setLevel(newLevel);
        return true;
    }

    public boolean setCharacterMana(int id, int newMana) {
        Character target = findById(id);
        if (target == null) {
            return false;
        }
        target.setMana(newMana);
        return true;
    }

    public boolean removeCharacter(int id) {
        Character target = findById(id);
        if (target == null) {
            return false;
        }
        return characters.remove(target);
    }

    public boolean isNameTaken(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        String target = name.trim();
        for (Character c : characters) {
            if (c.getName() != null && c.getName().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public int getNextId() {
        return nextId;
    }

    public int getTotalCharacters() {
        return characters.size();
    }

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