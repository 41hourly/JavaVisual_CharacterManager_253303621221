package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Mengelola koleksi objek {@link Character} beserta operasi pencarian,
 * pembaruan atribut, penghapusan, dan statistik dasar.
 */
public class CharacterManager {

    public static final int MAX_ROSTER_SIZE = 20;
    public static final int MAX_MAGE_LEVEL = 60;

    private final List<Character> characters = new ArrayList<>();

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

    public void addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Objek karakter tidak boleh null.");
        }
        if (characters.size() >= MAX_ROSTER_SIZE) {
            throw new IllegalArgumentException("Roster penuh! Maksimal " + MAX_ROSTER_SIZE + " karakter.");
        }
        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException("Nama '" + character.getName() + "' sudah digunakan.");
        }
        if (character.getType() == CharacterType.MAGE && character.getLevel() > MAX_MAGE_LEVEL) {
            throw new IllegalArgumentException("Mage maksimal level " + MAX_MAGE_LEVEL + ".");
        }
        if (character.getId() == 0) {
            character.setId(getNextId());
        }
        characters.add(character);
    }

    public int getNextId() {
        return characters.size() + 1;
    }

    public List<Character> findByName(String name) {
        List<Character> matches = new ArrayList<>();
        if (name == null) {
            return Collections.unmodifiableList(matches);
        }
        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                matches.add(character);
            }
        }
        return Collections.unmodifiableList(matches);
    }

    public void setCharacterLevel(int id, int level) {
        for (Character character : characters) {
            if (character.getId() == id) {
                if (character.getType() == CharacterType.MAGE && level > MAX_MAGE_LEVEL) {
                    throw new IllegalArgumentException("Mage maksimal level " + MAX_MAGE_LEVEL + ".");
                }
                character.setLevel(level);
                return;
            }
        }
        throw new IllegalArgumentException("Karakter dengan ID " + id + " tidak ditemukan.");
    }

    public List<Character> getAllCharacters() {
        return Collections.unmodifiableList(characters);
    }
}