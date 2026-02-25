package dev.algorithm.array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class TwoPointers_BOJ2470 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int[] base = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            base[i] = Integer.parseInt(st.nextToken());
        }

        int[] answer = findOptimalPair(base, 0);

        StringBuilder sb = new StringBuilder();
        for (int ans : answer) {
            sb.append(ans + " ");
        }
        sb.deleteCharAt(sb.length() - 1);

        System.out.println(sb);
    }

    static int[] findOptimalPair(int[] base, int target) {
        Arrays.sort(base);

        int head = 0;
        int tail = base.length - 1;

        int diff = Integer.MAX_VALUE;
        int[] answer = new int[2];

        while (head < tail) {
            int sum = base[head] + base[tail];
            int currentdiff = Math.abs(target - sum);

            if (diff > currentdiff) {
                diff = currentdiff;
                answer[0] = base[head];
                answer[1] = base[tail];
            }

            if (sum == target) {
                break;
            }
            if (sum < target) {
                head++;
            }
            if (sum > target) {
                tail--;
            }
        }
        return answer;
    }
}
