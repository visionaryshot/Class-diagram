import unittest
from source_code.my_list import MyList

class TestMyList(unittest.TestCase):

    def test_new_list_is_empty(self):
        lst = MyList()
        self.assertEqual(lst.size(), 0)

    def test_add_single_element(self):
        lst = MyList()
        lst.add("Emma")
        self.assertEqual(lst.size(), 1)
        self.assertEqual(lst.get(0), "Emma")

    def test_add_multiple_elements(self):
        lst = MyList()
        lst.add("Emma")
        lst.add("John")
        self.assertEqual(lst.size(), 2)
        self.assertEqual(lst.get(1), "John")

    def test_get_element_by_index(self):
        lst = MyList()
        lst.add("Emma")
        lst.add("John")
        self.assertEqual(lst.get(0), "Emma")
        self.assertEqual(lst.get(1), "John")

    def test_get_invalid_index_raises_error(self):
        lst = MyList()
        lst.add("Emma")
        with self.assertRaises(IndexError):
            lst.get(5)


if __name__ == "__main__":
    unittest.main()
