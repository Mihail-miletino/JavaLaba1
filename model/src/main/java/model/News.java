package model;

import model.nosql.NewsContentDO;
import model.sql.NewsDO;
import java.time.LocalDateTime;

public class News {
    private int id;
    private String title;
    private String text;
    private int likes;
    private int categoryId;
    private boolean isPublished;

    public News() {}

    public News(NewsDO sqlData, NewsContentDO nosqlData) {
        this.id = sqlData.getId();
        this.title = sqlData.getTitle();
        this.categoryId = sqlData.getCategoryId();
        this.isPublished = sqlData.isPublished();
        if (nosqlData != null) {
            this.text = nosqlData.getText();
            this.likes = nosqlData.getLikes();
        }
    }

    // Бизнес-правила (без изменений)
    public void publish() {
        if (this.title == null || this.title.trim().isEmpty()) {
            throw new IllegalStateException("Нельзя опубликовать новость без заголовка");
        }
        this.isPublished = true;
    }

    public void changeTitle(String newTitle) {
        if (this.isPublished) throw new IllegalStateException("Нельзя менять заголовок опубликованной новости");
        if (newTitle == null || newTitle.trim().isEmpty()) throw new IllegalArgumentException("Заголовок не может быть пустым");
        this.title = newTitle;
    }

    // Геттеры и сеттеры для всех полей
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public int getLikes() { return likes; }
    public void setLikes(int likes) { this.likes = likes; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public boolean isPublished() { return isPublished; }
    public void setPublished(boolean published) { isPublished = published; }
}
