class MyList:
    def __init__(self):
        self.data = [None for _ in range(5)]
        self._size = 0

    def add(self, item):
        if self._size < len(self.data):
            self.data[self._size] = item
            self._size += 1
        else:
            print("List Overflow")

    def get(self, index):
        if index < 0 or index >= self._size:
            raise IndexError(f"Index: {index}")
        return self.data[index]

    def size(self):
        return self._size
