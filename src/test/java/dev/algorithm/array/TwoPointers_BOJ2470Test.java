package dev.algorithm.array;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TwoPointers_BOJ2470Test {

    @Test
    void testTargetZeroMixedValues() {
        int[] input = {-24, -99, -1, 98, 97};

        assertThat(TwoPointers_BOJ2470.findOptimalPair(input, 0))
                .containsExactly(-99, 98);
    }

    @Test
    @DisplayName("제일 먼저 발견되는 한 쌍이 정답")
    void testCustomTargetValue() {
        int[] input = {1, 3, 5, 8, 12};
        int target = 10;

        assertThat(TwoPointers_BOJ2470.findOptimalPair(input, target))
                .containsExactly(1, 8);
    }

    @Test
    void testExactTargetMatch() {
        int[] input = {-100, -2, 0, 2, 100};

        assertThat(TwoPointers_BOJ2470.findOptimalPair(input, 0))
                .containsExactly(-100, 100);
    }
}