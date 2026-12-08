package model.sql.dao;

import dao.IDao;
import model.sql.NewsDO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqlDao implements IDao<NewsDO, Integer> {
    // Путь к файлу БД создастся автоматически в корне проекта
    private static final String URL = "jdbc:sqlite:news.db";

    public SqlDao() {
        initTable();
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    private void initTable() {
        String sql = "CREATE TABLE IF NOT EXISTS news (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "category_id INTEGER," +
                "is_published BOOLEAN" +
                ");";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Ошибка инициализации SQLite: " + e.getMessage());
        }
    }

    @Override
    public void save(NewsDO entity) {
        if (entity.getId() == 0) {
            String sql = "INSERT INTO news(title, category_id, is_published) VALUES(?, ?, ?)";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, entity.getTitle());
                pstmt.setInt(2, entity.getCategoryId());
                pstmt.setBoolean(3, entity.isPublished());
                pstmt.executeUpdate();
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    entity.setId(rs.getInt(1));
                }
            } catch (SQLException e) {
                throw new RuntimeException("Ошибка сохранения в SQL", e);
            }
        } else {
            String sql = "UPDATE news SET title=?, category_id=?, is_published=? WHERE id=?";
            try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, entity.getTitle());
                pstmt.setInt(2, entity.getCategoryId());
                pstmt.setBoolean(3, entity.isPublished());
                pstmt.setInt(4, entity.getId());
                pstmt.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Ошибка обновления в SQL", e);
            }
        }
    }

    @Override
    public NewsDO findById(Integer id) {
        String sql = "SELECT * FROM news WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new NewsDO(
                        rs.getInt("id"), rs.getString("title"),
                        rs.getInt("category_id"), rs.getBoolean("is_published")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<NewsDO> findAll() {
        List<NewsDO> list = new ArrayList<>();
        String sql = "SELECT * FROM news";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new NewsDO(
                        rs.getInt("id"), rs.getString("title"),
                        rs.getInt("category_id"), rs.getBoolean("is_published")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM news WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
