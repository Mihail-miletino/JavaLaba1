package controller.news.decor;

import controller.news.NewsInterface;
import model.News;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PositiveNewsDecorator extends NewsDecorator {
    private static final List<String> BAD_WORDS = Arrays.asList(
            "смерть", "война", "трагедия", "кризис", "катастрофа", "убийство"
    );

    public PositiveNewsDecorator(NewsInterface wrapped) {
        super(wrapped);
    }

    @Override
    public List<News> getAllNews() {
        return filterPositive(super.getAllNews());
    }

    @Override
    public List<News> searchByKeywords(String keyword) {
        return filterPositive(super.searchByKeywords(keyword));
    }

    private List<News> filterPositive(List<News> newsList) {
        return newsList.stream()
                .filter(n -> isPositive(n.getTitle()) && isPositive(n.getText()))
                .collect(Collectors.toList());
    }

    private boolean isPositive(String text) {
        if (text == null) return true;
        String lower = text.toLowerCase();
        return BAD_WORDS.stream().noneMatch(lower::contains);
    }
}
