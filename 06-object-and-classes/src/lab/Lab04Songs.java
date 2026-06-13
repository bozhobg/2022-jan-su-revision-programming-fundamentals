static class Song {
    String typeList;
    String name;
    String time;

    public Song() {
    }

    public Song(String typeList, String name, String time) {
        this.typeList = typeList;
        this.name = name;
        this.time = time;
    }

    public String getTypeList() {
        return this.typeList;
    }

    public void setTypeList(String typeList) {
        this.typeList = typeList;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}

void main() {


    int n = Integer.parseInt(IO.readln());
    List<Song> songs = new ArrayList<>();

    for (int i = 0; i < n; i++) {
//        {typeList}_{name}_{time}
        String[] input = IO.readln().split("_");
        songs.add(new Song(input[0], input[1], input[2]));
    }

    printNames(songs, IO.readln());
}

private void printNames(List<Song> songs, String typeList) {
//    defining using predicate in on method
//    DRY
    Predicate<Song> pred = s -> true;

    if (!"all".equals(typeList)) pred = s -> typeList.equals(s.getTypeList());

    songs.stream()
            .filter(pred)
            .forEach(s -> IO.println(s.getName()));
}

private void printAllNames(List<Song> songs) {
//    for (Song s : songs) IO.println(s.getName());
    songs.forEach(s -> IO.println(s.getName()));
}

private void printNamesByTypeList(List<Song> songs, String typeList) {
//    for (Song s : songs) if (s.getTypeList().equals(typeList)) IO.println(s.getName());
    songs.stream()
            .filter(s -> typeList.equals(s.getTypeList()))
            .forEach(s -> IO.println(s.getName()));
}