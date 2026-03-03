package dev.algorithm.array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PrefixSum_BOJ11659 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] prefixSumAry = new int[N + 1];

        st = new StringTokenizer(br.readLine());
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum += Integer.parseInt(st.nextToken());
            prefixSumAry[i] = sum;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int startIndex = Integer.parseInt(st.nextToken()) - 1;
            int endIndex = Integer.parseInt(st.nextToken());

            int answer = prefixSumAry[endIndex] - prefixSumAry[startIndex];
            sb.append(answer).append('\n');
        }

        System.out.println(sb);
    }
}
/*
숫자 5개, 합을 구해야할 개수 3
5개 : 5 4 3 2 1
1부터 3 까지
2부터 4 까지
5부터 5 까지

0   1   2   3   4   5
0   5   4   3   2   1
0   5   9   12  14  15

S % M = 0
(T - J) % M = 0

 */
