package repository;

import model.Category;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class CategoryRepository {
    private static final Map<Integer, Category> DB = new ConcurrentHashMap<>();
    private static final AtomicInteger idCounter = new AtomicInteger(0);

    static {
        DB.put(1, new Category(1, "Спорт"));
        DB.put(2, new Category(2, "Наука"));
        idCounter.set(2);
    }

    public List<Category> findAll() { return new ArrayList<>(DB.values()); }
    public Category findById(int id) { return DB.get(id); }

    public Category save(String name) {
        int id = idCounter.incrementAndGet();
        Category cat = new Category(id, name);
        DB.put(id, cat);
        return cat;
    }
}
