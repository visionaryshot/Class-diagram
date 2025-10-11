public class Pallindrome {
    public static boolean isPalindrome(String sentence) {
        char[] chars = sentence.toCharArray();

        for (int count = 0; count < chars.length / 2; count++) {
            if (chars[count] != chars[chars.length - 1 - count]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String[] array = {"hello", "raccar", "cohort", "mom"};


        for (int counter = 0; counter < array.length; counter++) {
            System.out.println(isPalindrome(array[counter]));
        }
    }
}