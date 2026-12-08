package model.sql;

public class NewsDO {
    private int id;
    private String title;
    private int categoryId;
    private boolean isPublished;

    public NewsDO() {}
    public NewsDO(int id, String title, int categoryId, boolean isPublished) {
        this.id = id;
        this.title = title;
        this.categoryId = categoryId;
        this.isPublished = isPublished;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public boolean isPublished() { return isPublished; }
    public void setPublished(boolean published) { isPublished = published; }
}
