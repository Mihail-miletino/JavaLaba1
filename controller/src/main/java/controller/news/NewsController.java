package controller.news;

import model.News;
import repository.NewsRepository;
import java.util.List;
import java.util.stream.Collectors;

public class NewsController implements NewsInterface {
    private final NewsRepository repository = new NewsRepository();

    @Override
    public List<News> getAll() {
        return repository.findAll();
    }

    @Override
    public News getById(int id) {
        return repository.findById(id);
    }

    @Override
    public News create(String title, String text, int categoryId) {
        News news = new News();
        news.setTitle(title);
        news.setText(text);
        news.setCategoryId(categoryId);
        news.publish(); // Бизнес-правило из лабы №5
        return repository.save(news);
    }

    @Override
    public void delete(int id) {
        // В рамках лабы можно оставить пустым или добавить метод в репозиторий
    }

    @Override
    public List<News> searchByKeywords(String keyword) {
        return getAll().stream()
                .filter(n -> (n.getTitle() != null && n.getTitle().toLowerCase().contains(keyword.toLowerCase())) ||
                        (n.getText() != null && n.getText().toLowerCase().contains(keyword.toLowerCase())))
                .collect(Collectors.toList());
    }
}
