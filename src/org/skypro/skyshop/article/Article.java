package org.skypro.skyshop.article;

import org.skypro.skyshop.Searchable;

public  class Article implements Searchable {
    private final String nameArticle;
    private final String textArticle;

    public Article(String nameArticle, String textArticle) {
        if (nameArticle == null || nameArticle.isBlank()) {
            throw new IllegalArgumentException("Название статьи не может быть null или пустым");
        }
        if (textArticle == null || textArticle.isBlank()) {
            throw new IllegalArgumentException("Текст статьи не может быть null или пустым");
        }
        this.nameArticle = nameArticle;
        this.textArticle = textArticle;
    }

    @Override
    public String getSearchTerm() {
        return nameArticle + " " + textArticle;
    }

    @Override
    public String getType() {

        return "ARTICLE";
    }

    public String getName() {
        return nameArticle;  // Имя = название статьи
    }

    @Override
    public String toString() {
        return nameArticle + "\n" + textArticle;
    }
}


