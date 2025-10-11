class MyStack:
    def __init__(self):
        self.name = [None for _ in range(5)]
        self.counter = 0

    def is_empty(self):
        return self.counter == 0

    def push(self, data):
        if self.counter < len(self.name):
            self.name[self.counter] = data
            self.counter += 1
        else:
            print("Stack Overflow")

    def pop(self):
        if self.is_empty():
            print("Stack Underflow")
            return None
        self.counter -= 1
        return self.name[self.counter]
