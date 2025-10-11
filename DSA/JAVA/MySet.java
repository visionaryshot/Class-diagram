class MySet {
    String[] value = new String[5];
    int size = 0;

    void add(String item) {
        for (int counter = 0; counter < size; counter++) {
            if (value[counter].equals(item))
                return;
        }
        if (size < value.length) {
            value[size++] = item;
        } else {
            System.out.println("Set Overflow");
        }
    }

    boolean contains(String item) {
        for (int counter = 0; counter < size; counter++) {
            if (value[counter].equals(item))
                return true;
        }
        return false;
    }

    int size() {
        return size;
    }
}