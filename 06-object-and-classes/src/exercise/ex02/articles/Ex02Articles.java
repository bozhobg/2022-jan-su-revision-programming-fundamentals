package exercise.ex02.articles;

class Ex02Articles {
    static void main() {
        String[] params = IO.readln().split(", ");
        Article article = new Article(params[0], params[1], params[2]);
        int n = Integer.parseInt(IO.readln());

        for (int i = 0; i < n; i++) {
            String input = IO.readln();
            params = input.split(": ");

            switch (params[0]) {
                case "Edit":
                    article.edit(params[1]);
                    break;
                case "ChangeAuthor":
                    article.changeAuthor(params[1]);
                    break;
                case "Rename":
                    article.rename(params[1]);
                    break;
            }
        }

        IO.println(article);
    }
}