package model.nosql;

public class NewsContentDO {
    private int newsId;
    private String text;
    private int likes;

    public NewsContentDO() {}
    public NewsContentDO(int newsId, String text, int likes) {
        this.newsId = newsId;
        this.text = text;
        this.likes = likes;
    }

    public int getNewsId() { return newsId; }
    public void setNewsId(int newsId) { this.newsId = newsId; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public int getLikes() { return likes; }
    public void setLikes(int likes) { this.likes = likes; }
}
