package com.example;

/**
 * Chuong trinh vi du cho bai tap kiem thu.
 * Phuong thuc {@link #classify(int[])} chua it nhat 1 vong lap (for)
 * va nhieu lenh re nhanh (if / else-if).
 */
public class ScoreAnalyzer {

    /**
     * Phan loai danh sach diem theo thang 0..100.
     *
     * @param scores mang diem can phan loai
     * @return mot trong cac gia tri:
     *         - "NO_DATA"   neu mang null hoac rong
     *         - "INVALID"   neu co it nhat mot diem ngoai khoang [0, 100]
     *         - "EXCELLENT" neu diem trung binh &gt;= 90
     *         - "GOOD"      neu 80 &lt;= diem trung binh &lt; 90
     *         - "AVERAGE"   neu 50 &lt;= diem trung binh &lt; 80
     *         - "POOR"      neu diem trung binh &lt; 50
     */
    public static String classify(int[] scores) {
        // Re nhanh 1: kiem tra du lieu dau vao
        if (scores == null || scores.length == 0) {
            return "NO_DATA";
        }

        int sum = 0;
        // Vong lap: duyet qua tung diem de tinh tong
        for (int s : scores) {
            // Re nhanh 2: diem khong hop le thi ket thuc som
            if (s < 0 || s > 100) {
                return "INVALID";
            }
            sum += s;
        }

        double avg = (double) sum / scores.length;

        // Re nhanh 3, 4, 5, 6: phan loai theo diem trung binh
        if (avg >= 90) {
            return "EXCELLENT";
        } else if (avg >= 80) {
            return "GOOD";
        } else if (avg >= 50) {
            return "AVERAGE";
        } else {
            return "POOR";
        }
    }
}
