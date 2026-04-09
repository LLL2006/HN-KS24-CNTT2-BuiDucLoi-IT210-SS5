| Tiêu chí | (A) Copy-paste Header/Footer | (B) Layout Dialect (`layout:decorate`) |
| -------- | ------------------- | ------------------------------ |
| Tính DRY |  Vi phạm (lặp code) |  Tuân thủ DRY                  |
| 🛠Bảo trì |  Sửa 1 chỗ → sửa nhiều file |  Sửa 1 lần                     |
| Cấu trúc |  Rời rạc            |  Rõ ràng, có layout            |
| Mở rộng  | Khó thêm trang      |  Dễ mở rộng                    |
| iệu suất dev | Nhanh lúc đầu       |  Setup ban đầu lâu hơn         |
| Độ khó  | Dễ                  | Cần hiểu Layout Dialect        |
| Debug  | Khó (do trùng code) |  Dễ                            |

Layout Dialect là extension của Thymeleaf → cần đăng ký Bean để:

Kích hoạt cú pháp layout:*
Cho phép tái sử dụng layout
Giảm lặp code (DRY)