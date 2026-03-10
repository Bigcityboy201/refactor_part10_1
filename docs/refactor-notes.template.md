# Refactor Notes (Template)

## 1) SOLID
### ISP
- Problem:client không cần thực hiện những method nó không cần sử dụng
- Refactor:chuyển orderService thành OrderCommandService,OrderQueryService,Notifier,OrderExporter
- Result:Không vi phạm SRP và ISP

### DIP
- Problem:Khi discount,gửi mail vi phạm dip và ocp
- Refactor: 1)Đối với discount:factory để tạo kind:loại giảm giá,key:loại giảm giá theo kind,calculate:tính giảm giá
            +)sau đó sử dụng strategy để implementation lại các loại giảm giá gồm giảm theo khách và mã
            +)sử dụng factory + strategy để phân loại giảm theo kind và loại giảm giá kind của key
            +)tạo class để tính giảm giá dựa vào việc đã phân chia giảm giá 
            2)Đối với gửi mail:tạo inteface để biết gửi mail cho ai và gửi như thế nào 
            +)sau đó sử dụng 1 class implement lại phương thức để gửi cho khách vip 
            +)Tạo inteface trong đó chứ sự kiện gọi
            +)Sau đó tạo class VipNotificationListener
   
- Result:giải quyết dip + ocp

## 2) Design Patterns
### Strategy (Discount)
- Before:Có nhiều loại giảm giá chẳng hạn như là giảm theo mã,giảm theo khách
- After:sử dụng strategy và factory để sử lí
- Extensibility:dễ dàng thêm 1 strategy discount mới chẳng hạn giảm 30%,40% mà không cần sửa

### Observer (OrderCreated)
- Event:OrderCreatedEvent được publish khi đơn hàng được tạo thành công.
- Listener:OrderCreatedListener lắng nghe sự kiện này để thực hiện các xử lý sau đơn hàng.
Ví dụ: gửi email cho khách VIP thông qua các EmailSender implementation.

## 3) DRY
- Duplication removed:
1)tạo validator:để tránh lặp code
2)tạo mapper
- Shared components:
1)Sử dụng các Mapper để chuyển đổi giữa DTO và Domain/Entity, giúp tái sử dụng logic 
mapping trong nhiều service và controller.

## 4) KISS
- Methods simplified:trong create đã tách thành các validator,create trong entity bảo vệ domain,
discount được tính riêng,gửi mail...
- Complexity reduced:trong discount đã loại bỏ hoàn toàn if else thông qua việc sử dụng factory +strategy

## 5) Clean Code
- Naming improvements:
- Logging improvements:thay print->log
- Tests:bổ sung các gồm happy path và edge case