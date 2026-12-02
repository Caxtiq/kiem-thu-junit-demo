# kiem-thu-junit-demo

Bài tập môn Kiểm thử phần mềm: viết chương trình Java (có **vòng lặp** và **rẽ nhánh**) nhờ AI hỗ trợ,
đưa lên GitHub, sau đó **tạo issue** và **giải quyết từng issue** bằng các ca kiểm thử jUnit.

## Chương trình

Phương thức `com.example.ScoreAnalyzer#classify(int[] scores)` phân loại danh sách điểm (thang 0..100):

| Kết quả      | Điều kiện                                     |
| ------------ | --------------------------------------------- |
| `NO_DATA`    | mảng `null` hoặc rỗng                          |
| `INVALID`    | có ít nhất một điểm ngoài khoảng `[0, 100]`    |
| `EXCELLENT`  | điểm trung bình ≥ 90                           |
| `GOOD`       | 80 ≤ điểm trung bình < 90                      |
| `AVERAGE`    | 50 ≤ điểm trung bình < 80                      |
| `POOR`       | điểm trung bình < 50                           |

Chương trình có **1 vòng lặp `for`** duyệt mảng và **nhiều lệnh rẽ nhánh** (`if`, `else-if`).

## Cách chạy

Yêu cầu: JDK 17+ và Maven.

```bash
# Chạy chương trình
mvn compile exec:java

# Chạy toàn bộ ca kiểm thử jUnit (kèm báo cáo bao phủ Jacoco ở target/site/jacoco/)
mvn test
```

## Lịch sử công việc theo issue

1. Issue #1 – Viết ca kiểm thử jUnit **bao phủ tất cả các câu lệnh** (statement coverage).
2. Issue #2 – Viết ca kiểm thử jUnit **bao phủ tất cả các đường đi** (path coverage).

Mỗi issue được giải quyết bằng một commit riêng (commit message tham chiếu số issue).
