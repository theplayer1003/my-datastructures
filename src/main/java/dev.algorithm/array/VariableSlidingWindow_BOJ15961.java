package dev.algorithm.array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class VariableSlidingWindow_BOJ15961 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        final int N = Integer.parseInt(st.nextToken());
        final int d = Integer.parseInt(st.nextToken());
        final int k = Integer.parseInt(st.nextToken());
        final int c = Integer.parseInt(st.nextToken());

        int[] sushiList = new int[N];
        for (int i = 0; i < N; i++) {
            sushiList[i] = Integer.parseInt(br.readLine());
        }

        int[] sushi = new int[d + 1];
        sushi[c] += 1;
        int uniqueCount = 1;

        for (int i = 0; i < k; i++) {
            if (sushi[sushiList[i]] == 0) {
                uniqueCount++;
            }
            sushi[sushiList[i]]++;
        }

        int maxUniqueCount = uniqueCount;

        for (int i = 0; i < N; i++) {
            sushi[sushiList[i]]--;
            if (sushi[sushiList[i]] == 0) {
                uniqueCount--;
            }

            int tail = sushiList[(i + k) % N];
            if (sushi[tail] == 0) {
                uniqueCount++;
            }
            sushi[sushiList[(i + k) % N]]++;

            maxUniqueCount = Math.max(maxUniqueCount, uniqueCount);
        }

        System.out.println(maxUniqueCount);
    }
}
/*
디큐를 쓴다고 한들 핵심은 그게 아니라
종류가 몇 가지인지 어떻게 빠르게 판단하냐는 것.
Set을 사용한 풀이는 매번 길이 k의 리스트를 순회해 해시 함수를 계산하고 새로운 Set을 객체 메모리에 할당한다
O(k) 의 시간 복잡도 반복.

이를 O(1) 로 빠르게 처리하기 위해 d 를 활용해보자.
 */
