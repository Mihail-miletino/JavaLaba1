package controller.category;

import model.Category;
import model.CategoryStorage;
import model.News;
import model.NewsStorage;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryController {
    private final CategoryStorage storage = CategoryStorage.getInstance();
    private final NewsStorage newsStorage = NewsStorage.getInstance();

    public List<Category> getAll() { return storage.getAll(); }
    public Category create(String name) { return storage.add(name); }

    public List<Category> getCategoriesWithNews() {
        List<News> allNews = newsStorage.getAll();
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
