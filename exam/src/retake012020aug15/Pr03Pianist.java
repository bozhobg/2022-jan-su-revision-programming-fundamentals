package retake012020aug15;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

class Pr03Pianist {

    private class Piece {
        private String name;
        private String composer;
        private String key;

        Piece(String name, String composer, String key) {
            this.name = name;
            this.composer = composer;
            this.key = key;
        }

        String getName() {
            return name;
        }

        String getComposer() {
            return composer;
        }

        String getKey() {
            return key;
        }

        void setKey(String key) {
            this.key = key;
        }

        @Override
        public String toString() {
            return "%s -> Composer: %s, Key: %s".formatted(this.name, this.composer, this.key);
        }
    }

    void main() {
        Map<String, Piece> piecesMap = readData();
        executeCommands(piecesMap);
        IO.println(piecesMap.values().stream()
                .map(Piece::toString)
                .collect(Collectors.joining(System.lineSeparator())));
    }

    private void executeCommands(Map<String, Piece> piecesMap) {
        String input = IO.readln();

        while (!"Stop".equals(input)) {
            String[] split = input.split("\\|");
            String command = split[0];
            String pieceName = split[1];

            switch (command) {
                case "Add":
//                    Add|{piece}|{composer}|{key}
                    addPiece(piecesMap, pieceName, split[2], split[3]);
                    break;
                case "Remove":
//                    Remove|{piece}
                    removePiece(piecesMap, pieceName);
                    break;
                case "ChangeKey":
//                    ChangeKey|{piece}|{new key}
                    changeKey(piecesMap, pieceName, split[2]);
                    break;
            }

            input = IO.readln();
        }
    }

    private void changeKey(Map<String, Piece> piecesMap, String pieceName, String newKey) {
        Piece piece = piecesMap.get(pieceName);

        if (piece == null) {
            IO.println("Invalid operation! %s does not exist in the collection.".formatted(pieceName));
        } else {
            piece.setKey(newKey);
            IO.println("Changed the key of %s to %s!".formatted(pieceName, newKey));
        }
    }

    private void removePiece(Map<String, Piece> piecesMap, String pieceName) {
        if (piecesMap.containsKey(pieceName)) {
            piecesMap.remove(pieceName);
            IO.println("Successfully removed %s!".formatted(pieceName));
        } else {
            IO.println("Invalid operation! %s does not exist in the collection.".formatted(pieceName));
        }
    }

    private void addPiece(Map<String, Piece> piecesMap, String pieceName, String composer, String key) {
        if (piecesMap.containsKey(pieceName)) {
            IO.println("%s is already in the collection!".formatted(pieceName));
        } else {
            piecesMap.put(pieceName, new Piece(pieceName, composer, key));
            IO.println("%s by %s in %s added to the collection!".formatted(pieceName, composer, key));
        }
    }

    private Map<String, Piece> readData() {
        int piecesCount = Integer.parseInt(IO.readln());
        Map<String, Piece> piecesMap = new LinkedHashMap<>();

        for (int p = 0; p < piecesCount; p++) {
            String[] split = IO.readln().split("\\|");
//           {piece}|{composer}|{key}
            piecesMap.put(split[0], new Piece(split[0], split[1], split[2]));
        }

        return piecesMap;
    }
}
