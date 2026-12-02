# Trùng Tang — Fabric 1.21.11

Bản mod Minecraft Java lấy cảm hứng từ truyền thuyết dân gian Việt Nam. **Phiên bản 0.1.0 (thử nghiệm; chưa xác nhận build thành công).**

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
