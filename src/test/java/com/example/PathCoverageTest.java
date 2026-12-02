package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Cac ca kiem thu bao phu tat ca duong di (path coverage) cho
 * phuong thuc {@link ScoreAnalyzer#classify(int[])}.
 *
 * Vi vong lap for co the lap vo han so lan, ta gioi han theo quy uoc
 * thong thuong: vong lap duoc xet o 0 lan, 1 lan va > 1 lan lap.
 * Tu do phuong thuc co 8 duong di phan biet P1 -> P8, moi test duoi day
 * di qua dung mot duong (kem 1 ca bo sung P3b cung duong di voi P3).
 */
class PathCoverageTest {

    // P1: mang null -> dieu kien dau vao dung ngay -> khong vao vong lap -> NO_DATA
    @Test
    @DisplayName("P1: mang null -> khong vao vong lap -> NO_DATA")
    void p1_nullArray() {
        assertEquals("NO_DATA", ScoreAnalyzer.classify(null));
    }

    // P2: mang rong -> dieu kien length == 0 dung -> vong lap chay 0 lan -> NO_DATA
    @Test
    @DisplayName("P2: mang rong -> vong lap chay 0 lan -> NO_DATA")
    void p2_emptyArray() {
        assertEquals("NO_DATA", ScoreAnalyzer.classify(new int[]{}));
    }

    // P3: vong lap chay 1 lan, s = -5 < 0 dung ngay lan dau -> INVALID
    @Test
    @DisplayName("P3: sai ngay lan lap dau (s < 0) -> INVALID")
    void p3_invalidAtFirstIteration_negative() {
        assertEquals("INVALID", ScoreAnalyzer.classify(new int[]{-5}));
    }

    // P3b (bo sung): cung duong di voi P3 nhung dieu kien sai khac (s > 100)
    @Test
    @DisplayName("P3b: cung duong P3, sai do s > 100 -> INVALID")
    void p3b_invalidAtFirstIteration_overMax() {
        assertEquals("INVALID", ScoreAnalyzer.classify(new int[]{105}));
    }

    // P4: vong lap chay > 1 lan: phan tu dau hop le, phan tu thu hai sai -> INVALID
    @Test
    @DisplayName("P4: lap > 1 lan, sai o lan thu hai -> INVALID")
    void p4_invalidAtSecondIteration() {
        assertEquals("INVALID", ScoreAnalyzer.classify(new int[]{50, -3}));
    }

    // P5: vong lap chay > 1 lan hoan tat, avg = 93.5 >= 90 -> EXCELLENT
    @Test
    @DisplayName("P5: lap > 1 lan hoan tat, avg >= 90 -> EXCELLENT")
    void p5_excellent() {
        assertEquals("EXCELLENT", ScoreAnalyzer.classify(new int[]{95, 92}));
    }

    // P6: vong lap chay dung 1 lan hoan tat, avg = 85 -> GOOD
    @Test
    @DisplayName("P6: lap dung 1 lan hoan tat, 80 <= avg < 90 -> GOOD")
    void p6_good() {
        assertEquals("GOOD", ScoreAnalyzer.classify(new int[]{85}));
    }

    // P7: vong lap chay > 1 lan hoan tat, avg = 52.5 -> AVERAGE
    @Test
    @DisplayName("P7: lap > 1 lan hoan tat, 50 <= avg < 80 -> AVERAGE")
    void p7_average() {
        assertEquals("AVERAGE", ScoreAnalyzer.classify(new int[]{60, 45}));
    }

    // P8: vong lap chay > 1 lan hoan tat, avg = 35 < 50 -> POOR
    @Test
    @DisplayName("P8: lap > 1 lan hoan tat, avg < 50 -> POOR")
    void p8_poor() {
        assertEquals("POOR", ScoreAnalyzer.classify(new int[]{30, 40}));
    }
}
