Bước 1: Người dùng click "Chỉnh sửa"

<a th:href="@{'/bai3/edit/' + ${dish.id}}">Chỉnh sửa</a>
Trình duyệt gửi request:
GET /bai3/edit/{id}

Bước 2: Controller nhận request

@GetMapping("/bai3/edit/{id}")
Nhận id từ URL (@PathVariable)
Gọi Service để lấy dữ liệu

Bước 3: Service xử lý

Dish dish = service.findById(id);
Có 2 trường hợp:
Có dữ liệu → trả về Dish
Không có → trả về null

Bước 4: Controller xử lý kết quả
Nếu tìm thấy:
Đưa object vào Model
model.addAttribute("dish", dish);
return "edit-dish";

Nếu KHÔNG tìm thấy (bẫy dữ liệu):
model.addAttribute("error", "Không tìm thấy món ăn yêu cầu!");
return "redirect:/bai3/dishes";

Bước 5: View edit-dish.html

Nhận object:
<form th:object="${dish}">
Binding dữ liệu:
<input th:field="*{name}">
<input th:field="*{price}">