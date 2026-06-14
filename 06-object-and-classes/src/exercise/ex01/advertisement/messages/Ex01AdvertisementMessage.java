package exercise.ex01.advertisement.messages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

class Ex01AdvertisementMessage {
    void main() {
        List<String> phrases = new ArrayList<>(Arrays.asList("Excellent product.", "Such a great product.",
                "I always use that product.", "Best product of its category.", "Exceptional product.",
                "I can’t live without this product."));
        List<String> events = new ArrayList<>(Arrays.asList("Now I feel good.", "I have succeeded with this product.",
                "Makes miracles. I am happy of the results!", "I cannot believe but now I feel awesome.",
                "Try it yourself, I am very satisfied.", "I feel great!"));
        List<String> authors = new ArrayList<>(Arrays.asList("Diana", "Petya", "Stella", "Elena", "Katya",
                "Iva", "Annie", "Eva"));
        List<String> cities = new ArrayList<>(Arrays.asList("Burgas", "Sofia", "Plovdiv", "Varna", "Ruse"));

        List<Message> messages = generateMessages(Integer.parseInt(IO.readln()), phrases, events, authors, cities);

        messages.forEach(IO::println);
    }

    private List<Message> generateMessages(int count, List<String> phrases, List<String> events,
                                           List<String> authors, List<String> cities) {
        List<Message> generated = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            generated.add(new Message(
                    getRandom(phrases),
                    getRandom(events),
                    getRandom(authors),
                    getRandom(cities)
            ));
        }

        return generated;
    }

    private <E> E getRandom(List<E> list) {
        Random rnd = new Random();

        return list.get(rnd.nextInt(list.size()));
    }
}