package exercise.ex04.articles.v2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Ex04ArticlesV2 {

    void main() {
        List<Article> articles = readArticles(Integer.parseInt(IO.readln()));
        sortByCriteria(articles, IO.readln());
        articles.forEach(IO::println);
    }

    private void sortByCriteria(List<Article> articles, String criteria) {
        switch (criteria) {
            case "title":
                articles.sort(Comparator.comparing(Article::getTitle));
                break;
            case "content":
                articles.sort(Comparator.comparing(Article::getContent));
                break;
            case "author":
                articles.sort(Comparator.comparing(Article::getAuthor));
                break;
        }
    }

    private List<Article> readArticles(int n) {
        List<Article> articles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] input = IO.readln().split(", ");
            articles.add(new Article(input[0], input[1], input[2]));
        }

        return articles;
    }
}
