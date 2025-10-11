import unittest
from source_code.queue import MyQueue

class TestMyQueue(unittest.TestCase):

    def test_that_queue_is_empty(self):
        queue = MyQueue()
        self.assertTrue(queue.is_empty())

    def test_to_add_element_to_queue(self):
        queue = MyQueue()
        queue.add("Ola")
        self.assertFalse(queue.is_empty())

    def test_remove_empty_returns_none(self):
        queue = MyQueue()
        self.assertIsNone(queue.remove())

    def test_add_and_remove_element(self):
        queue = MyQueue()
        queue.add("Ola")
        queue.add("Fareed")
        self.assertEqual(queue.remove(), "Ola")
        self.assertEqual(queue.remove(), "Fareed")
        self.assertTrue(queue.is_empty())


if __name__ == "__main__":
    unittest.main()
