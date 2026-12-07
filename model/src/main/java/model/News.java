package model;

import java.time.LocalDateTime;

public class News {
    private int id;
    private String title;
    private String text;
    private String imageUrl;
    private LocalDateTime publishDate;
    private int likes;
    private int categoryId;

    // Бизнес-флаг
    private boolean isPublished = false;

    public News() {}

    // Конструктор для бизнеса (без id, id назначает контроллер)
    public News(String title, String text, int categoryId) {
        this.title = title;
        this.text = text;
        this.categoryId = categoryId;
        this.publishDate = LocalDateTime.now();
        this.likes = 0;
        this.imageUrl = "";
    }

    // --- БИЗНЕС-ПРАВИЛА (Задача 3) ---

    public void publish() {
        if (this.title == null || this.title.trim().isEmpty()) {
            throw new IllegalStateException("Нельзя опубликовать новость без заголовка");
        }
        this.isPublished = true;
    }

    public void changeTitle(String newTitle) {
        if (this.isPublished) {
            throw new IllegalStateException("Нельзя менять заголовок опубликованной новости");
        }
        if (newTitle == null || newTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Заголовок не может быть пустым");
        }
        this.title = newTitle;
    }

    // Геттеры и сеттеры (сеттеры оставляем только для мапперов БД)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getText() { return text; }
    public String getImageUrl() { return imageUrl; }
    public LocalDateTime getPublishDate() { return publishDate; }
    public int getLikes() { return likes; }
    public int getCategoryId() { return categoryId; }
    public boolean isPublished() { return isPublished; }
    public void setPublished(boolean published) { isPublished = published; }
    public void setText(String text) { this.text = text; }
}
