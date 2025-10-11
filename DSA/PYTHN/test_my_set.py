import unittest
from source_code.my_set import MySet  

class TestMySet(unittest.TestCase):

    def test_that_set_is_empty(self):
        s = MySet()
        self.assertEqual(s.size(), 0)

    def test_to_add_element(self):
        s = MySet()
        s.add("Fareed")
        self.assertTrue(s.contains("Fareed"))
        self.assertEqual(s.size(), 1)

    def test_no_duplicates_allowed(self):
        s = MySet()
        s.add("Fareed")
        s.add("Fareed")
        self.assertEqual(s.size(), 1)

    def test_contains_after_addition(self):
        s = MySet()
        s.add("Ola")
        self.assertTrue(s.contains("Ola"))
        self.assertFalse(s.contains("Grace"))


if __name__ == "__main__":
    unittest.main()
