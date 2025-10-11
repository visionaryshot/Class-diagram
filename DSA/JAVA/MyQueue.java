class MyQueue {
    String[] value = new String[5];
    int rear = 0, size = 0;


    void add(String item) {
        if (size < value.length) {
            value[rear] = item;
            rear = (rear + 1) % value.length;
            size++;
        } else {
            System.out.println("Queue Overflow");
        }
    }

    boolean isEmpty() {
        return size == 0;
    }

    Object remove() {
        if (size == 0) {
            System.out.println("Queue Underflow");
            return null;
        }
        return null;
    }
}

