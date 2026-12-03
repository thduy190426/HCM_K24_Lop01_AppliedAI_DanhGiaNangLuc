# Bài làm Applied AI

Họ tên: Trần Hoàng Duy      
Mã sinh viên: PTIT-HCM-047  
Lớp: CNTT1
Repository: https://github.com/thduy190426/HCM_K24_Lop01_AppliedAI_DanhGiaNangLuc
Công cụ AI đã dùng (ví dụ ChatGPT, Gemini, Claude, Copilot): ChatGPT, Gemini

## 1. Nhật ký dùng AI (Mục 4.4 – tối thiểu 5 dòng, mỗi dòng đủ 4 cột)

| # | Bạn hỏi / giao việc gì cho AI | AI trả lời / sinh ra gì (tóm tắt) | Bạn giữ, sửa hay bỏ – vì sao | Bạn kiểm chứng bằng cách nào (lệnh, test, kết quả) |
|---|---|---|---|---|
| 1 |  |  |  |  |
| 2 |  |  |  |  |
| 3 |  |  |  |  |
| 4 |  |  |  |  |
| 5 |  |  |  |  |

## 2. Lỗi đã sửa (Mục 4.1)

| Lỗi | Nguyên nhân (tệp, dòng) | Cách sửa | Test chứng minh |
|---|---|---|---|
| B1 | `TicketService.java` dòng 38 dùng `Sort.by("createdAt").ascending().and(Sort.by("id").ascending())` nên đưa ticket cũ nhất lên đầu | Đổi sang `Sort.by("createdAt").descending().and(Sort.by("id").descending())` | `InternTierTest.b1_danhSachYeuCauMoiNhatLenDau` (`./gradlew.bat test`) |
| B2 | `TicketService.java` dòng 22 cho phép chuyển thẳng `"OPEN"` sang `"CLOSED"` trong `CHUYEN` | Sửa `"OPEN", List.of("IN_PROGRESS")` để chặn `OPEN -> CLOSED` trả `409 INVALID_TRANSITION` | `InternTierTest.b2_chanOpenSangClosed_vaChoPhepCacBuocHopLe` (`./gradlew.bat test`) |
| B3 | `TicketService.java` dòng 65 kiểm tra `moi.equals("CLOSED")` thay vì `"RESOLVED"` nên chuyển sang `RESOLVED` không ghi `resolvedAt` | Đổi điều kiện dòng 65 sang `moi.equals("RESOLVED")` để ghi `resolvedAt = LocalDateTime.now().withNano(0)`; giữ xóa `null` khi về `IN_PROGRESS` | `InternTierTest.b3_ghiResolvedAtKhiResolved_vaXoaKhiMoLai` (`./gradlew.bat test`) |

## 3. Tính năng AI POST /api/ai/triage (Mục 4.3)

### Prompt hệ thống bạn dùng (dán nguyên văn)

### Bạn xử lý thế nào khi mô hình trả sai định dạng, bịa dữ liệu, hoặc dịch vụ lỗi

### Một lần AI (trợ lý lập trình) gợi ý sai và bạn phát hiện ra
