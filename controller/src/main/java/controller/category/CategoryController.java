package controller.category;

import model.Category;
import model.News;
import repository.CategoryRepository;
import repository.NewsRepository;
import java.util.List;
import java.util.stream.Collectors;

public class CategoryController {
    private final CategoryRepository repository = new CategoryRepository();
    private final NewsRepository newsRepository = new NewsRepository();

    public List<Category> getAll() { return repository.findAll(); }
    public Category create(String name) { return repository.save(name); }

    public List<Category> getCategoriesWithNews() {
        List<News> allNews = newsRepository.findAll();
        return getAll().stream()
                .filter(c -> allNews.stream().anyMatch(n -> n.getCategoryId() == c.getId()))
                .collect(Collectors.toList());
    }

    public List<Category> searchByKeywords(String keyword) {
        return getAll().stream()
                .filter(c -> c.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
