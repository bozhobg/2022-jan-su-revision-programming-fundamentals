package lab;

class Lab03SubstringRegex {
    
    void main() {
        String toRemove = IO.readln();
        String toEdit = IO.readln();
        while (toEdit.contains(toRemove)) toEdit = toEdit.replaceAll(toRemove, "");
        IO.println(toEdit);
    }
}
