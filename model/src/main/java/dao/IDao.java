package dao;

import java.util.List;

/**
 * T - тип-класс DO, ID - тип ключа
 */
public interface IDao<T, ID> {
    void save(T entity);
    T findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
}
