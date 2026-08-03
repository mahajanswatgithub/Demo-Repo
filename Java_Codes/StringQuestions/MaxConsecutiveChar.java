package StringQuestions;

public class MaxConsecutiveChar {
    public static void main(String[] args) {
        String s = "aaabbbbbccccddddd";
        char maxConsecutiveChar = findMaxConsecutiveChar(s);
        System.out.println("Max Consecutive Character: " + maxConsecutiveChar);
    }

    private static char findMaxConsecutiveChar(String s) {
        
        char[] chars = s.toCharArray();
        char maxChar = chars[0];
        int currentCount = 1;
        int maxCount = 1;

        for (int i = 1; i < chars.length; i++) {
            if (chars[i] == chars[i - 1]) {
                currentCount++;
            } else {
                currentCount = 1;
            }

            if (currentCount > maxCount) {
                maxCount = currentCount;
                maxChar = chars[i];
            }
        }

        return maxChar;
    }
}

