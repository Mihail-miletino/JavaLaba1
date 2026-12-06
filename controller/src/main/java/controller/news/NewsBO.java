package controller.news;

import model.News;
import model.NewsStorage;
import java.util.List;
import java.util.stream.Collectors;

public class NewsBO implements NewsInterface {
    private final NewsStorage storage = NewsStorage.getInstance();

    @Override
    public List<News> getAllNews() {
        return storage.getAll();
    }

    @Override
    public News addNews(String title, String text, int categoryId) {
        return storage.add(title, text, categoryId);
    }

    @Override
    public News getNewsById(int id) {
        return storage.getById(id);
    }

    @Override
    public List<News> searchByKeywords(String keyword) {
        return getAllNews().stream()
                .filter(n -> n.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                        n.getText().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
