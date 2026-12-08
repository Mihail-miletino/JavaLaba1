package view.dto;

import model.Category;
import model.News;

public class Mapper {
    public static NewsItemDTO toDTO(News n) {
        if (n == null) return null;

        // Убрали n.getPublishDate() из параметров!
        return new NewsItemDTO(
                n.getId(),
                n.getTitle(),
                n.getText(),
                n.getLikes(),
                n.getCategoryId()
        );
    }

    public static CategoryDTO toDTO(Category c) {
        if (c == null) return null;
        return new CategoryDTO(c.getId(), c.getName());
    }
}
