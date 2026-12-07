package controller;

import controller.category.CategoryBO;
import controller.news.NewsController;
import controller.news.NewsInterface;
import controller.news.decor.PositiveNewsDecorator;
import model.Category;
import model.News;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class FacadeController {
    private final CategoryBO categoryBO = new CategoryBO();

    // 5.2. Заменили тип поля на Интерфейс
    private NewsInterface newsController;

    public FacadeController() {
        // 5.3. Создаем экземпляр с декоратором или без, используя метод проверки даты
        if (isNewYearSoon()) {
            this.newsController = new PositiveNewsDecorator(new NewsController());
        } else {
            this.newsController = new NewsController();
        }
    }

    // 5.1. Метод проверки текущей даты (меньше месяца до конца года)
    public boolean isNewYearSoon() {
        LocalDate today = LocalDate.now();
        // Если месяц Декабрь и осталось меньше 31 дня (то есть мы просто в декабре)
        return today.getMonth() == Month.DECEMBER;
        // В идеале: return today.plusMonths(1).getYear() > today.getYear();
        // Но для простоты и чтобы это можно было проверить, оставим декабрь.
    }

    // --- Делегирование методов в newsController ---
    public List<News> getAllNews() {
        return newsController.getAll();
    }

    public News addNews(String title, String text, int categoryId) {
        return newsController.create(title, text, categoryId);
    }

    public News getNewsById(int id) {
        return newsController.getById(id);
    }

    public List<News> searchNewsByKeywords(String keyword) {
        List<News> targetNews = new ArrayList<>();

        // 1 и 2. Получить список БО Новость по ключевым словам (через декоратор)
        targetNews.addAll(newsController.searchByKeywords(keyword));

        // 3. Получить список БО Категория по ключевым словам
        List<Category> categoriesByKeyword = categoryBO.searchByKeywords(keyword);

        // 4 и 5. Извлечь из категорий все БО Новость (исключить повторы)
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

    // --- Делегирование методов для категорий ---
    public List<Category> getAllCategories() { return categoryBO.getAllCategories(); }
    public Category addCategory(String name) { return categoryBO.addCategory(name); }
    public List<Category> getCategoriesWithNews() { return categoryBO.getCategoriesWithNews(); }
}
