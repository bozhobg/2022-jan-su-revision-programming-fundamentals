package lab;

class Lab03Substring {
    
    void main() {
        String toRemove = IO.readln();
        String toEdit = IO.readln();
        int index = toEdit.indexOf(toRemove);

        while (index != -1) {
            toEdit = toEdit.replace(toRemove, "");

            index = toEdit.indexOf(toRemove);
        }

        IO.println(toEdit);
    }
}
