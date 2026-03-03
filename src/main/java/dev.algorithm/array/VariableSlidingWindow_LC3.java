package dev.algorithm.array;

public class VariableSlidingWindow_LC3 {
    public static void main(String[] args) {
        System.out.println(VariableSlidingWindow_LC3.lengthOfLongestSubstring("pwwkew"));
    }

    public static int lengthOfLongestSubstring(String s) {

        char[] charArray = s.toCharArray();
        boolean[] used = new boolean[128];
        int head = 0;
        int tail = 0;
        int maxLen = 0;

        while (tail < charArray.length) {
            char currentChar = charArray[tail];

            while (used[currentChar]) {
                used[charArray[head]] = false;
                head++;
            }

            used[currentChar] = true;

            maxLen = Math.max(maxLen, tail - head + 1);
            tail++;
        }

        return maxLen;
    }
}

/*
50000
A, a
65,97
 */

/*
pwwkew

p   w   w   k   e   w

 */