import unittest
from source_code.my_stack import MyStack

class TestMyStack(unittest.TestCase):

    def test_that_stack_is_empty(self):
        stack = MyStack()
        self.assertTrue(stack.is_empty())

    def test_to_push_element(self):
        stack = MyStack()
        stack.push("Fareed")
        self.assertFalse(stack.is_empty())

    def test_to_pop_element(self):
        stack = MyStack()
        stack.push("Fareed")
        self.assertEqual(stack.pop(), "Fareed")
        self.assertTrue(stack.is_empty())

    def test_last_in_first_out_order(self):
        stack = MyStack()
        stack.push("Fareed")
        stack.push("ola")
        self.assertEqual(stack.pop(), "ola")
        self.assertEqual(stack.pop(), "Fareed")

    def test_pop_empty_returns_none(self):
        stack = MyStack()
        self.assertIsNone(stack.pop())


if __name__ == "__main__":
    unittest.main()
