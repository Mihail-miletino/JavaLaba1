package controller.news.decor;

import controller.news.NewsInterface;
import model.News;
import java.util.List;

public abstract class NewsDecorator implements NewsInterface {
    protected final NewsInterface wrapped;

    public NewsDecorator(NewsInterface wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public List<News> getAllNews() {
        return wrapped.getAllNews();
    }

    @Override
    public List<News> searchByKeywords(String keyword) {
        return wrapped.searchByKeywords(keyword);
    }

    @Override
    public News addNews(String title, String text, int categoryId) {
        return wrapped.addNews(title, text, categoryId);
    }

    @Override
    public News getNewsById(int id) {
        return wrapped.getNewsById(id);
    }
}
