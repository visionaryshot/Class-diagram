public class BracketChecker {
    public static boolean isBracketClosed(String input) {
        int round = 0;
        int square = 0;
        int curly = 0;
        boolean atLeastOneClosed = false;

        for (char counter : input.toCharArray()) {
            if (counter == '(') round++;
            else if (counter == ')') {
                if (round > 0) {
                    round--;
                    atLeastOneClosed = true;
                } else return atLeastOneClosed;
            }

            else if (counter == '[') square++;
            else if (counter == ']') {
                if (square > 0) {
                    square--;
                    atLeastOneClosed = true;
                } else return atLeastOneClosed;
            }

            else if (counter == '{') curly++;
            else if (counter == '}') {
                if (curly > 0) {
                    curly--;
                    atLeastOneClosed = true;
                } else return atLeastOneClosed;
            }
        }


        return (round == 0 && square == 0 && curly == 0) || atLeastOneClosed;
    }

    public static void main(String[] args) {
        String input = "{([])}";
        System.out.println(isBracketClosed(input));
    }
}
