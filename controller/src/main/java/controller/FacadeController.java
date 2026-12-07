package controller;

import controller.category.CategoryController;
import controller.news.NewsController;
import controller.news.NewsInterface;
import controller.news.decor.NewsControllerLoggable;
import controller.news.decor.PositiveNewsDecorator;
import model.Category;
import model.News;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class FacadeController {
    private final CategoryController categoryController = new CategoryController();

    // 5.2 Заменили тип поля на Интерфейс
    private final NewsInterface newsController;

    public FacadeController() {
        // 5.3 Доработка создания экземпляра с использованием метода isNewYearSoon()
        NewsInterface baseController = new NewsController();

        // Оборачиваем в логирование/кэш (Задача 2)
        NewsInterface loggableController = new NewsControllerLoggable(baseController);

        // Оборачиваем в декоратор позитива (если нужно)
        if (isNewYearSoon()) {
            this.newsController = new PositiveNewsDecorator(loggableController);
        } else {
            this.newsController = loggableController;
        }
    }

    // 5.1 Метод проверки текущей даты
    public boolean isNewYearSoon() {
        LocalDate today = LocalDate.now();
        return today.getMonth() == Month.DECEMBER; // Декабрь -> меньше месяца до НГ
    }

    // --- Делегирование в контроллер новостей ---
    public List<News> getAllNews() { return newsController.getAll(); }
    public News addNews(String title, String text, int categoryId) { return newsController.create(title, text, categoryId); }
    public News getNewsById(int id) { return newsController.getById(id); }

    public List<News> searchNewsByKeywords(String keyword) {
        List<News> targetNews = new ArrayList<>(newsController.searchByKeywords(keyword));
        List<Category> categoriesByKeyword = categoryController.searchByKeywords(keyword);

        for (Category category : categoriesByKeyword) {
            List<News> newsInCategory = newsController.getAll().stream()
                    .filter(n -> n.getCategoryId() == category.getId())
                    .toList();

            for (News n : newsInCategory) {
                if (targetNews.stream().noneMatch(existing -> existing.getId() == n.getId())) {
                    targetNews.add(n);
                }
            }
        }
        return targetNews;
    }

    // --- Делегирование в контроллер категорий ---
    public List<Category> getAllCategories() { return categoryController.getAll(); }
    public Category addCategory(String name) { return categoryController.create(name); }
    public List<Category> getCategoriesWithNews() { return categoryController.getCategoriesWithNews(); }
}
