package dev.algorithm.array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DifferenceArray_BOJ19951 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] ary = new int[N+1];
        int[] diffary = new int[N + 2];

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            ary[i] = Integer.parseInt(st.nextToken());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int startIndex = Integer.parseInt(st.nextToken());
            int endIndex = Integer.parseInt(st.nextToken());
            int work = Integer.parseInt(st.nextToken());

            diffary[startIndex] += work;
            diffary[endIndex + 1] -= work;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            diffary[i] = diffary[i] + diffary[i - 1];

            ary[i] = ary[i] + diffary[i];
            sb.append(ary[i] + " ");
        }

        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb);
    }
}
