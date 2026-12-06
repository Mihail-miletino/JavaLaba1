package controller.news;

import model.News;
import java.util.List;

public interface NewsInterface {
    List<News> getAllNews();
    List<News> searchByKeywords(String keyword);
    News addNews(String title, String text, int categoryId);
    News getNewsById(int id);
}
