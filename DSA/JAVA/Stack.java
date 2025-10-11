class MyStack {
    String[] name = new String[5];
    int counter = 0;

    boolean isEmpty() {
        return counter == 0;
    }

    void push(String data) {
        if (counter < name.length) {
            name[counter++] = data;
        } else {
            System.out.println("Stack Overflow");
        }
    }

    String pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return null;
        }
        return name[--counter];
    }
}
