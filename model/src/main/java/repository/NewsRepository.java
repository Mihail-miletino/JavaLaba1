package repository;

import model.News;
import model.nosql.NewsContentDO;
import model.sql.NewsDO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class NewsRepository {
    // Имитация SQL таблицы
    private static final Map<Integer, NewsDO> SQL_DB = new ConcurrentHashMap<>();
    // Имитация NoSQL коллекции
    private static final Map<Integer, NewsContentDO> NOSQL_DB = new ConcurrentHashMap<>();
    private static final AtomicInteger idCounter = new AtomicInteger(0);

    // Добавление тестовых данных (Задача 3)
    static {
        NewsDO n1 = new NewsDO(1, "Тестовая новость 1", 1, true);
        SQL_DB.put(1, n1);
        NOSQL_DB.put(1, new NewsContentDO(1, "Текст первой новости", 10));

        NewsDO n2 = new NewsDO(2, "Тестовая новость 2", 2, true);
        SQL_DB.put(2, n2);
        NOSQL_DB.put(2, new NewsContentDO(2, "Текст второй новости", 5));

        idCounter.set(2);
    }

    public List<News> findAll() {
        List<News> result = new ArrayList<>();
        for (NewsDO sqlData : SQL_DB.values()) {
            NewsContentDO nosqlData = NOSQL_DB.get(sqlData.getId());
            result.add(new News(sqlData, nosqlData));
        }
        return result;
    }

    public News findById(int id) {
        NewsDO sqlData = SQL_DB.get(id);
        if (sqlData == null) return null;
        return new News(sqlData, NOSQL_DB.get(id));
    }

    public News save(News news) {
        int id = news.getId();
        if (id == 0) {
            id = idCounter.incrementAndGet();
            news.setId(id);
        }

        // Сохраняем в SQL часть
        NewsDO sqlData = new NewsDO(id, news.getTitle(), news.getCategoryId(), news.isPublished());
        SQL_DB.put(id, sqlData);

        // Сохраняем в NoSQL часть
        NewsContentDO nosqlData = new NewsContentDO(id, news.getText(), news.getLikes());
        NOSQL_DB.put(id, nosqlData);

        return news;
    }
}
