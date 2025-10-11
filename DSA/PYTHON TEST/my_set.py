class MySet:
    def __init__(self):
        self.value = [None for _ in range(5)]
        self._size = 0

    def add(self, item):
        for i in range(self._size):
            if self.value[i] == item:
                return

        if self._size < len(self.value):
            self.value[self._size] = item
            self._size += 1
        else:
            print("Set Overflow")

    def contains(self, item):
        for i in range(self._size):
            if self.value[i] == item:
                return True
        return False

    def size(self):
        return self._size
