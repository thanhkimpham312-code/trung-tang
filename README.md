# Trùng Tang — Fabric 1.21.11

Bản mod Minecraft Java lấy cảm hứng từ truyền thuyết dân gian Việt Nam. **Phiên bản 0.2.0 (thử nghiệm; chưa xác nhận build thành công).**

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
- Trong giờ xấu, khi **người chơi** trực tiếp hoặc bằng vũ khí bắn hạ một mob, **toàn bộ mob cùng loại** đang sống trong phạm vi **32 block** tính từ mob bị giết sẽ chết theo.
- Không tác động lên người chơi. Các sinh vật cùng loài bị chết theo không kích hoạt thêm một lượt dây chuyền. Nếu tự chết do ngã, lửa, quái vật khác v.v. thì không kích hoạt.
- Thay giờ xấu trong `src/main/java/vn/trungtang/BadHourSystem.java`, mảng `BAD_HOURS`. Thay bán kính tại hằng số `RADIUS_BLOCKS`.
- **Chú ý:** Sinh vật nuôi, dân làng và quái vật cũng có thể bị ảnh hưởng khi cùng loại trong khu vực; hãy cẩn thận.

### Thử giờ xấu

```mcfunction
/time set 17000
/summon zombie ~ ~ ~
/summon zombie ~3 ~ ~
/summon zombie ~6 ~ ~
```

Giết một zombie bằng kiếm: hai zombie còn lại sẽ chết theo. Thử lại vào **12:00** bằng `/time set 6000` thì sẽ **không** có hiệu ứng. Không dùng `/kill` để kiểm tra vì lệnh này không tính là người chơi đánh chết mob.

