# Trùng Tang — Fabric 1.21.11

Bản mod Minecraft Java lấy cảm hứng từ truyền thuyết dân gian Việt Nam. **Phiên bản 0.3.0 (thử nghiệm; chưa xác nhận build thành công).**

## Tính năng

- **Thần Trùng:** quái vật mắt đỏ, xuất hiện hiếm ở Overworld ban đêm và gây Bóng Tối.
- **Trùng Tang:** quái vật mắt vàng săn người chơi sau khi chết rồi hồi sinh; 3 lần ám, gây Bóng Tối và Yếu Đuối.
- **Bùa Trấn Trùng:** chuột phải để xóa dấu ám và xua hai quái trong bán kính 24 block.
- Texture riêng cho hai quái, hai trứng triệu hồi, bùa và công thức chế tạo.

## Lệnh thử

```mcfunction
/give @s trungtang:bua_tran_trung 8
/give @s trungtang:than_trung_spawn_egg 1
/give @s trungtang:trung_tang_spawn_egg 1
/summon trungtang:than_trung ~ ~ ~
/summon trungtang:trung_tang ~ ~ ~
/time set night
```

Chế bùa: Redstone ở ô trên giữa và dưới giữa; Paper – Gold Nugget – Paper ở hàng giữa; tạo 2 lá bùa.

## Build file .jar trên GitHub

Vào [Actions](https://github.com/thanhkimpham312-code/trung-tang/actions) → **Build Minecraft Fabric Mod** → chọn một workflow thành công → tải artifact `trung-tang-1.21.11`. Giải nén artifact để lấy `.jar`.

Cần Minecraft Java **1.21.11**, **Fabric Loader**, **Fabric API** tương ứng và **Java 21**. Chép file JAR vào `.minecraft/mods/`.

**Chưa kiểm chứng:** Gradle build, hoạt động mob trong Minecraft và độ tương thích thư viện. Bộ đếm ám lưu tạm trong RAM server (khởi động lại sẽ mất).

Tài liệu tham khảo: https://docs.fabricmc.net/develop/entities/first-entity

## Đồng hồ ngày/đêm và giờ xấu (v0.2.0)

- Đồng hồ 24 giờ **chỉ hiện giờ và phút (HH:mm) tại góc trên bên phải**, chữ trắng ở giờ thường, không có nền, số ngày, buổi hay tên mod.
- Đồng hồ sử dụng thời gian Minecraft (không phải thời gian thật). Chu kỳ ngày/đêm vẫn là chu kỳ mặc định Minecraft: 24.000 tick/ngày (20 phút thời gian thực nếu chạy đủ 20 TPS).
- Giờ xấu mặc định: **23:00–01:59** và **03:00–04:59** theo thời gian Minecraft. **Chỉ đổi chữ số giờ sang màu đỏ**, không hiện thông báo khác trên đồng hồ.
- Trong giờ xấu, khi **người chơi** giết một mob, mọi mob **cùng loại trong bán kính hình cầu 50 block** được đánh dấu **phát sáng**, sau đó chết **từng con theo thứ tự ngẫu nhiên**, mỗi cái chết cách nhau khoảng **2–5 giây**.
- Không tác động lên người chơi. Sinh vật đã đánh dấu sẽ không kích hoạt thêm chuỗi trùng tang. Nếu mob tự chết vì ngã, lửa hay bị quái vật khác giết thì không bắt đầu chuỗi.
- Thay giờ xấu trong `src/main/java/vn/trungtang/BadHourSystem.java`, mảng `BAD_HOURS`. Thay bán kính tại hằng số `RADIUS_BLOCKS`.
- **Chú ý:** Sinh vật nuôi, dân làng và quái vật cũng có thể bị ảnh hưởng khi cùng loại trong khu vực; hãy cẩn thận.

### Thử giờ xấu

```mcfunction
/time set 17000
/summon zombie ~ ~ ~
/summon zombie ~3 ~ ~
/summon zombie ~6 ~ ~
```

Giết một zombie bằng kiếm: hai zombie còn lại được đánh dấu rồi lần lượt chết theo thứ tự ngẫu nhiên. Thử lại vào **12:00** bằng `/time set 6000` thì sẽ **không** có hiệu ứng. Không dùng `/kill` để kiểm tra vì lệnh này không tính là người chơi đánh chết mob.


## Trùng tang chết lần lượt (v0.3.0)

Khi người chơi hạ một mob trong giờ xấu và còn mob cùng loại trong phạm vi 50 block, thông báo ở chat được gửi nguyên văn:

> trùng tang, tất cả những người trong gia đình chết từng người một

- Mob cùng loại được đánh dấu ngay lúc kích hoạt bằng hiệu ứng **Glowing**. Thứ tự chết được xáo trộn ngẫu nhiên trước khi chuỗi bắt đầu.
- Từng mob đã đánh dấu sẽ chết sau các khoảng chờ ngẫu nhiên 40–100 tick (tương đương 2–5 giây nếu server giữ 20 TPS), không còn chết cùng lúc.
- Chỉ áp dụng với mob, không áp dụng với người chơi; có thể ảnh hưởng cả thú nuôi và dân làng thuộc cùng một loại với mob khởi phát.
- Chuỗi được quản lý trong bộ nhớ máy chủ. Khi khởi động lại server giữa chuỗi, các cái chết chưa xảy ra sẽ không được tiếp tục (giới hạn của bản thử nghiệm).
- Có thể đổi bán kính tại `BadHourSystem.RADIUS_BLOCKS`; khoảng chờ tại `MIN_DELAY_TICKS` và `MAX_DELAY_TICKS`.

Các đề xuất mở rộng có nguồn tham khảo nằm tại [Ý tưởng bổ sung](docs/Y-TUONG-MO-RONG.md).
