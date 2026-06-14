package exercise.ex01.advertisement.messages;

class Message {
    private String phrase;
    private String event;
    private String author;
    private String city;

    public Message(String phrase, String event, String author, String city) {
        this.phrase = phrase;
        this.event = event;
        this.author = author;
        this.city = city;
    }

    public String getPhrase() {
        return phrase;
    }

    public String getEvent() {
        return event;
    }

    public String getAuthor() {
        return author;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
//        {phrase} {event} {author} – {city}
        return String.format("%s %s %s - %s", this.phrase, this.event, this.author, this.city);
    }
}
