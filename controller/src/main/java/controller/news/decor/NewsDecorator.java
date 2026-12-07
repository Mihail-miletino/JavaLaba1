package controller.news.decor;

import controller.news.NewsInterface;
import model.News;
import java.util.List;

public abstract class NewsDecorator implements NewsInterface {
    protected final NewsInterface wrapped;

    public NewsDecorator(NewsInterface wrapped) {
        this.wrapped = wrapped;
    }

    @Override public List<News> getAll() { return wrapped.getAll(); }
    @Override public News getById(int id) { return wrapped.getById(id); }
    @Override public News create(String title, String text, int categoryId) { return wrapped.create(title, text, categoryId); }
    @Override public void delete(int id) { wrapped.delete(id); }
    @Override public List<News> searchByKeywords(String keyword) { return wrapped.searchByKeywords(keyword); }
}
