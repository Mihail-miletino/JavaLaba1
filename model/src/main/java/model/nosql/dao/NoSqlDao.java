package model.nosql.dao;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import dao.IDao;
import model.nosql.NewsContentDO;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NoSqlDao implements IDao<NewsContentDO, Integer> {
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DB_NAME = "news_db";
    private static final String COLLECTION_NAME = "news_contents";

    private MongoClient mongoClient;
    private MongoCollection<Document> collection;
    private boolean useFallback = false;

    // Заглушка, если реального Mongo нет (чтобы лаба запускалась)
    private final Map<Integer, NewsContentDO> fallbackDb = new HashMap<>();

    public NoSqlDao() {
        try {
            // Пытаемся подключиться к реальной MongoDB
            this.mongoClient = MongoClients.create(CONNECTION_STRING);
            MongoDatabase database = mongoClient.getDatabase(DB_NAME);
            this.collection = database.getCollection(COLLECTION_NAME);
            // Проверка соединения
            database.runCommand(new Document("ping", 1));
            System.out.println("Успешно подключено к MongoDB!");
        } catch (Exception e) {
            System.out.println("MongoDB не запущена. Используется эмуляция бинарного хранилища (Fallback).");
            this.useFallback = true;
        }
    }

    @Override
    public void save(NewsContentDO entity) {
        if (useFallback) {
            fallbackDb.put(entity.getNewsId(), entity);
            return;
        }
        Document doc = new Document("_id", entity.getNewsId())
                .append("text", entity.getText())
                .append("likes", entity.getLikes());

        if (collection.find(Filters.eq("_id", entity.getNewsId())).first() == null) {
            collection.insertOne(doc);
        } else {
            collection.replaceOne(Filters.eq("_id", entity.getNewsId()), doc);
        }
    }

    @Override
    public NewsContentDO findById(Integer newsId) {
        if (useFallback) {
            return fallbackDb.get(newsId);
        }
        Document doc = collection.find(Filters.eq("_id", newsId)).first();
        if (doc != null) {
            return new NewsContentDO(doc.getInteger("_id"), doc.getString("text"), doc.getInteger("likes"));
        }
        return null;
    }

    @Override
    public List<NewsContentDO> findAll() {
        List<NewsContentDO> list = new ArrayList<>();
        if (useFallback) {
            list.addAll(fallbackDb.values());
            return list;
        }
        for (Document doc : collection.find()) {
            list.add(new NewsContentDO(doc.getInteger("_id"), doc.getString("text"), doc.getInteger("likes")));
        }
        return list;
    }

    @Override
    public void deleteById(Integer newsId) {
        if (useFallback) {
            fallbackDb.remove(newsId);
            return;
        }
        collection.deleteOne(Filters.eq("_id", newsId));
    }
}
