package dev.algorithm.array;

public class TwoPointers_LC11 {
    public int maxArea(int[] height) {
        int head = 0;
        int tail = height.length - 1;

        int answer = Integer.MIN_VALUE;
        while (head < tail) {
            int currentWater = Math.min(height[head], height[tail]) * (tail - head);

            answer = Math.max(answer, currentWater);

            if (height[head] < height[tail]) {
                head++;
            } else {
                tail--;
            }
        }

        return answer;
    }
}
