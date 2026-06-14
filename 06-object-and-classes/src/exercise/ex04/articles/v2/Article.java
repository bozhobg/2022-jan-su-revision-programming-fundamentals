package exercise.ex04.articles.v2;

class Article {
    final private String title;
    final private String content;
    final private String author;

    Article(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
    }

    String getTitle() {
        return this.title;
    }

    String getContent() {
        return this.content;
    }

    String getAuthor() {
        return this.author;
    }

    @Override
    public String toString() {
        return String.format("%s - %s:%s", this.title, this.content, this.author);
    }
}
