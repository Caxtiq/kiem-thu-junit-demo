package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Cac ca kiem thu bao phu tat ca cau lenh (statement coverage) cho
 * phuong thuc {@link ScoreAnalyzer#classify(int[])}.
 *
 * Chien luoc: moi test thuc thi it nhat mot khoi cau lenh chua duoc thuc thi
 * boi cac test truoc do. Sau ca 6 test, moi cau lenh trong phuong thuc
 * classify() deu duoc di qua it nhat mot lan:
 *
 * Test 1 -> if (scores == null || ...) return "NO_DATA";
 * Test 2 -> vong lap for + if (s < 0 || s > 100) return "INVALID";
 * Test 3 -> return "EXCELLENT";
 * Test 4 -> return "GOOD";
 * Test 5 -> return "AVERAGE";
 * Test 6 -> return "POOR";
 */
class StatementCoverageTest {

    @Test
    @DisplayName("Thuc thi constructor ngam dinh cua lop")
    void implicitConstructorCovered() {
        // Jacoco tinh constructor ngam dinh la cau lenh, phai khoi tao it nhat mot lan
        new ScoreAnalyzer();
    }

    @Test
    @DisplayName("Thuc thi lenh return NO_DATA khi mang null")
    void noDataWhenNullArray() {
        assertEquals("NO_DATA", ScoreAnalyzer.classify(null));
    }

    @Test
    @DisplayName("Thuc thi than vong lap for va lenh return INVALID khi diem am")
    void invalidWhenNegativeScore() {
        assertEquals("INVALID", ScoreAnalyzer.classify(new int[]{-5}));
    }

    @Test
    @DisplayName("Thuc thi lenh return EXCELLENT khi diem trung binh >= 90")
    void excellentWhenAverageAtLeast90() {
        assertEquals("EXCELLENT", ScoreAnalyzer.classify(new int[]{95, 92}));
    }

    @Test
    @DisplayName("Thuc thi lenh return GOOD khi 80 <= diem trung binh < 90")
    void goodWhenAverage80to90() {
        assertEquals("GOOD", ScoreAnalyzer.classify(new int[]{85}));
    }

    @Test
    @DisplayName("Thuc thi lenh return AVERAGE khi 50 <= diem trung binh < 80")
    void averageWhenAverage50to80() {
        assertEquals("AVERAGE", ScoreAnalyzer.classify(new int[]{60, 45}));
    }

    @Test
    @DisplayName("Thuc thi lenh return POOR khi diem trung binh < 50")
    void poorWhenAverageBelow50() {
        assertEquals("POOR", ScoreAnalyzer.classify(new int[]{30, 40}));
    }
}
