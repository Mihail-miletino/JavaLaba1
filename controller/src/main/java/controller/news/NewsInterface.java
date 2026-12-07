package controller.news;

import model.News;
import java.util.List;

public interface NewsInterface {
    List<News> getAll();
    News getById(int id);
    News create(String title, String text, int categoryId);
    void delete(int id);
    List<News> searchByKeywords(String keyword);
}
