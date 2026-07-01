package more;

import java.util.ArrayList;
import java.util.List;

class More05HTML {
    void main() {
        String h1 = IO.readln();
        String article = IO.readln();
        List<String> comments = readComments();
        printHtml(h1, article, comments);
    }

    private void printHtml(String h1, String article, List<String> comments) {
        StringBuilder html = new StringBuilder();
        html.append(getInTags(h1, "h1")).append(System.lineSeparator());
        html.append(getInTags(article, "article")).append(System.lineSeparator());
        for (String comment : comments) html.append(getInTags(comment, "div")).append(System.lineSeparator());
        IO.println(html.toString().trim());
    }

    private String getInTags(String content, String tag) {
        return """
                 <%s>
                     %s
                 </%s>""".formatted(tag, content, tag);
    }

    private List<String> readComments() {
        List<String> comments = new ArrayList<>();
        String input = IO.readln();

        while (!"end of comments".equals(input)) {
            comments.add(input);

            input = IO.readln();
        }


        return comments;
    }
}