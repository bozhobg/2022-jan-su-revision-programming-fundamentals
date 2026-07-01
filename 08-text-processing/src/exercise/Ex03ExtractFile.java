package exercise;

class Ex03ExtractFile {

    void main() {
        String path = IO.readln();
        int foldersEnding = path.lastIndexOf("\\");
        int extensionIndex = path.lastIndexOf(".");

        IO.println("File name: %s".formatted(path.substring(foldersEnding + 1, extensionIndex)));
        IO.println("File extension: %s".formatted(path.substring(extensionIndex + 1)));
    }
}
