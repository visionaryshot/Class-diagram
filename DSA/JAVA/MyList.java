class MyList {
    String[] data = new String[5];
    int size = 0;

    void add(String item) {
        if (size < data.length) {
            data[size++] = item;
        } else {
            System.out.println("List Overflow");
        }
    }

    String get(int count) {
        if (count < 0 || count >= size) {
            throw new IndexOutOfBoundsException("Index: " + count);
        }
        return data[count];
    }

    int size() {
        return size;
    }
}
