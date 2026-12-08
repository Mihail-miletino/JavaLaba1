package repository;

import dao.IDao;
import model.News;
import model.nosql.NewsContentDO;
import model.nosql.dao.NoSqlDao;
import model.sql.NewsDO;
import model.sql.dao.SqlDao;

import java.util.ArrayList;
import java.util.List;

public class NewsRepository {
    // Заменили Map на DAO (Слайд 4)
    private final IDao<NewsDO, Integer> sqlDao;
    private final IDao<NewsContentDO, Integer> nosqlDao;

    public NewsRepository() {
        this.sqlDao = new SqlDao();
        this.nosqlDao = new NoSqlDao();
        initTestData(); // Вызов тестовых данных
    }

    private void initTestData() {
        // Если в БД нет ни одной новости, создаем тестовые
        if (sqlDao.findAll().isEmpty()) {
            News n1 = new News();
            n1.setTitle("Тестовая новость из SQLite");
            n1.setText("Контент сохранен в файл news.db и в MongoDB (или эмуляторе)");
            n1.setCategoryId(1);
            n1.publish();
            save(n1);

            System.out.println("Тестовые данные успешно добавлены в БД!");
        }
    }

    public List<News> findAll() {
        List<News> result = new ArrayList<>();
        // Берем все метаданные из SQL
        List<NewsDO> sqlData = sqlDao.findAll();

        // Для каждого id ищем контент в NoSQL
        for (NewsDO nDo : sqlData) {
            NewsContentDO contentDo = nosqlDao.findById(nDo.getId());
            result.add(new News(nDo, contentDo));
        }
        return result;
    }

    public News findById(int id) {
        NewsDO nDo = sqlDao.findById(id);
        if (nDo == null) return null;
        return new News(nDo, nosqlDao.findById(id));
    }

    public News save(News news) {
        // 1. Сохраняем в SQL и получаем сгенерированный ID
        NewsDO nDo = new NewsDO(news.getId(), news.getTitle(), news.getCategoryId(), news.isPublished());
        sqlDao.save(nDo);

        // 2. Присваиваем ID объекту News (вдруг он был 0)
        news.setId(nDo.getId());

        // 3. Сохраняем контент в NoSQL по этому ID
        NewsContentDO contentDo = new NewsContentDO(news.getId(), news.getText(), news.getLikes());
        nosqlDao.save(contentDo);

        return news;
    }

    public void delete(int id) {
        sqlDao.deleteById(id);
        nosqlDao.deleteById(id);
    }
}
