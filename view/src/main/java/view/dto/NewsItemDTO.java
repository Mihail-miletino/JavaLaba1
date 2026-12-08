package view.dto;

public class NewsItemDTO {
    private int id;
    private String title;
    private String text;
    private int likes;
    private int categoryId;

    // Убрали LocalDateTime publishDate
    public NewsItemDTO(int id, String title, String text, int likes, int categoryId) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.likes = likes;
        this.categoryId = categoryId;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getText() { return text; }
    public int getLikes() { return likes; }
    public int getCategoryId() { return categoryId; }
}
