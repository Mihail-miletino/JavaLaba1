package controller.news.decor;

import controller.news.NewsInterface;
import model.News;
import java.util.List;

public class NewsControllerLoggable extends NewsDecorator {
    public NewsControllerLoggable(NewsInterface wrapped) {
        super(wrapped);
    }

    @Override
    public List<News> getAll() {
        System.out.println("[CACHE/LOG] Вызов getAll() контроллера новостей");
        return super.getAll();
    }

    @Override
    public News create(String title, String text, int categoryId) {
        System.out.println("[CACHE/LOG] Вызов create() контроллера новостей. Сброс кэша.");
        return super.create(title, text, categoryId);
    }

    @Override
    public List<News> searchByKeywords(String keyword) {
        System.out.println("[CACHE/LOG] Вызов searchByKeywords() с ключом: " + keyword);
        return super.searchByKeywords(keyword);
    }
}
