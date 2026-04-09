Dish:
- id: Long
- name: String
- price: double
- isAvailable: boolean

Client (Browser)
↓  GET /bai2/dishes
Controller (DishController)
↓  gọi Service
Service (DishService)
↓  trả List<Dish>
Controller
↓  model.addAttribute("dishes", list)
View (dish-list.html - Thymeleaf)
↓
Hiển thị danh sách / hoặc thông báo rỗng