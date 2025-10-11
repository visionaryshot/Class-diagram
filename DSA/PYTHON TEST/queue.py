class MyQueue:
    def __init__(self):
        self.value = [None for _ in range(5)]
        self.rear = 0
        self.front = 0
        self.size = 0

    def add(self, item):
        if self.size < len(self.value):
            self.value[self.rear] = item
            self.rear = (self.rear + 1) % len(self.value)
            self.size += 1
        else:
            print("Queue Overflow")

    def is_empty(self):
        return self.size == 0

    def remove(self):
        if self.size == 0:
            print("Queue Underflow")
            return None
        item = self.value[self.front]
        self.front = (self.front + 1) % len(self.value)
        self.size -= 1
        return item
