package controller.news;

import model.News;
import model.NewsStorage;
import java.util.List;
import java.util.stream.Collectors;

public class NewsController implements NewsInterface {
    private final NewsStorage storage = NewsStorage.getInstance();

    @Override
    public List<News> getAll() {
        return storage.getAll();
    }

    @Override
    public News getById(int id) {
        return storage.getById(id);
    }

    @Override
    public News create(String title, String text, int categoryId) {
        // 1. Создаем объект (тут могут вылететь ошибки бизнес-логики, если title пустой, но лучше через publish)
        News news = new News(title, text, categoryId);
        // 2. Применяем бизнес-правило публикации (Задача 3)
        news.publish();
        // 3. Сохраняем
        return storage.save(news);
    }

    @Override
    public void delete(int id) {
        // Для простоты лабы можно не реализовывать полное удаление
    }

    @Override
    public List<News> searchByKeywords(String keyword) {
        return getAll().stream()
                .filter(n -> n.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                        n.getText().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
