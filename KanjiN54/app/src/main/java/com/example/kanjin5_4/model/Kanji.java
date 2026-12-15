package com.example.kanjin5_4.model;

import java.io.Serializable;

// Implements Serializable để truyền cả đối tượng Kanji qua Intent giữa các Activity
public class Kanji implements Serializable {
    private int id;
    private String character;
    private String hanViet;
    private String onyomi;
    private String kunyomi;
    private String meaning;
    private int strokeCount;
    private String level;
    private String example;
    private int isFavorite; // 0: chưa thích, 1: đã thích

    // Constructor đầy đủ (dùng khi đọc từ SQLite lên)
    public Kanji(int id, String character, String hanViet, String onyomi, String kunyomi,
                 String meaning, int strokeCount, String level, String example, int isFavorite) {
        this.id = id;
        this.character = character;
        this.hanViet = hanViet;
        this.onyomi = onyomi;
        this.kunyomi = kunyomi;
        this.meaning = meaning;
        this.strokeCount = strokeCount;
        this.level = level;
        this.example = example;
        this.isFavorite = isFavorite;
    }

    // Constructor không có id (dùng khi thêm mới Kanji)
    public Kanji(String character, String hanViet, String onyomi, String kunyomi,
                 String meaning, int strokeCount, String level, String example, int isFavorite) {
        this.character = character;
        this.hanViet = hanViet;
        this.onyomi = onyomi;
        this.kunyomi = kunyomi;
        this.meaning = meaning;
        this.strokeCount = strokeCount;
        this.level = level;
        this.example = example;
        this.isFavorite = isFavorite;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCharacter() { return character; }
    public void setCharacter(String character) { this.character = character; }

    public String getHanViet() { return hanViet; }
    public void setHanViet(String hanViet) { this.hanViet = hanViet; }

    public String getOnyomi() { return onyomi; }
    public void setOnyomi(String onyomi) { this.onyomi = onyomi; }

    public String getKunyomi() { return kunyomi; }
    public void setKunyomi(String kunyomi) { this.kunyomi = kunyomi; }

    public String getMeaning() { return meaning; }
    public void setMeaning(String meaning) { this.meaning = meaning; }

    public int getStrokeCount() { return strokeCount; }
    public void setStrokeCount(int strokeCount) { this.strokeCount = strokeCount; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getExample() { return example; }
    public void setExample(String example) { this.example = example; }

    public int getIsFavorite() { return isFavorite; }
    public void setIsFavorite(int isFavorite) { this.isFavorite = isFavorite; }
}