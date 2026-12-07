package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class NewsStorage {
    private static final NewsStorage INSTANCE = new NewsStorage();
    private final Map<Integer, News> newsMap = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(0);

    private NewsStorage() {}
    public static NewsStorage getInstance() { return INSTANCE; }

    public News save(News news) {
        if (news.getId() == 0) {
            news.setId(idCounter.incrementAndGet());
        }
        newsMap.put(news.getId(), news);
        return news;
    }

    public News getById(int id) { return newsMap.get(id); }
    public List<News> getAll() { return new ArrayList<>(newsMap.values()); }
}
