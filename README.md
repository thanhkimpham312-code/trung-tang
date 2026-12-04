# TRÙNG TANG — Minecraft Java / Fabric 1.21.11

**Source version 0.5.0.** Cơ chế lấy cảm hứng từ truyền thuyết dân gian Việt Nam; hoàn toàn là gameplay hư cấu.

## 1. Trùng Tang lan truyền

- Một người chơi giết mob và vẫn còn **mob cùng loại trong bán kính 50 block** sẽ kích hoạt hiện tượng Trùng Tang **bất kỳ giờ nào**.
- **Giờ xấu (23:00–01:59 và 03:00–04:59) vẫn có thể kích hoạt**, và đồng hồ góc trên phải chuyển chữ sang màu đỏ. Không bắt buộc đang là giờ xấu để xảy ra trùng tang.
- Các mob trong vùng được **đánh dấu theo UUID**, thứ tự chết được xáo trộn. Mỗi mob chết sau **15 tick (0,75 giây tại 20 TPS)** so với con trước, cho tới khi chuỗi kết thúc. Khi giờ xấu chuyển sang giờ bình thường, chuỗi đã kích hoạt **vẫn tiếp tục**.
- Trước khi nạn nhân chết, xuất hiện **nhiều particle SMOKE màu đen và CRIMSON_SPORE màu đỏ** quanh cơ thể; đã bỏ thực thể bóng Thần Trùng mờ ảo.
- Thông báo màu đỏ: **TRÙNG TANG, cả gia đình chết từng người một**.
- **Cứ 5 lần hiện tượng bắt đầu có nạn nhân được đánh dấu** trong mỗi chiều không gian thì cố triệu hồi **một boss Thần Trùng** gần người chơi gây ra lần thứ 5. Có thể xuất hiện thêm boss nếu đang có một boss khác; trong hang sẽ dùng vị trí triệu hồi dự phòng.
- Không truyền lời nguyền từ những mob chết do chính chuỗi; mob đã đánh dấu không tham gia chuỗi mới. Player không phải nạn nhân của chuỗi đồng loại.
- Các chuỗi đang chạy lưu ở RAM máy chủ, chưa lưu qua lần khởi động lại.

## 2. Thần Trùng — boss đầu chim

- Model 3D xây dựng lại: **đầu quái điểu, mỏ đỏ dài và cong, mào, cánh nhiều lớp, lông đuôi, móng vuốt**, texture tối màu thay bản tím trước.
- **250 HP**, tốc độ di chuyển 0.30, dịch chuyển tới gần người chơi đang bị truy đuổi khi cách trên 20 block.
- **Không có Bùa Trấn Trùng trong inventory:** đòn đánh cận chiến của boss sẽ kết liễu ngay.
- **Có Bùa Trấn Trùng bất kỳ ô trong inventory hoặc tay phụ:** boss đánh **6 damage xuyên giáp**, thay vì one-shot. Bùa không nhất thiết phải cầm trên tay.
- **Miễn nhiễm toàn bộ sát thương từ vũ khí**, kể cả vũ khí phù phép và Kiếm Trừ Tà. Boss vẫn có thể nhận sát thương do môi trường.
- **Khi player chết**, Thần Trùng đang nhắm tới player biến mất ngay, và death message do boss giết được chặn từ server.
- Bỏ cơ chế boss xuất hiện ngẫu nhiên trước đây. Boss được kích hoạt theo **mỗi 5 hiện tượng Trùng Tang**.

## 3. Kiếm Trừ Tà và Huyết Cẩu

- Hạ chó/sói Minecraft (wolf) bằng player làm rơi **Huyết Cẩu**.
- Dùng **đe**: ô 1 đặt **kiếm gỗ vanilla**, ô 2 đặt **Huyết Cẩu**, phí **3 cấp kinh nghiệm**. Kết quả là vật phẩm mới **Kiếm Trừ Tà** có texture và ID riêng, không phủ lên rìu hay kiếm khác.
- Kiếm Trừ Tà: **3 damage** với sinh vật thường; **10 damage** với **Trùng Tang** (và các tà ma tương thích được hỗ trợ sau); **1.7 attack speed**; **360 durability**.
- **Ngoại lệ quan trọng:** boss Thần Trùng **không mất máu** trước bất kỳ vũ khí nào, kể cả Kiếm Trừ Tà, theo yêu cầu miễn nhiễm tuyệt đối.

## 4. Trứng triệu hồi

- **Đã bỏ hoàn toàn Trứng Trùng Tang** khỏi đăng ký item và creative tab.
- **Trứng Thần Trùng** có icon tối màu, dấu đỏ được vẽ lại. Kiểm tra bằng `/give @s trungtang:than_trung_spawn_egg`.

## 5. Test và build

```mcfunction
/time set 6000
/give @s minecraft:wooden_sword
/give @s trungtang:huyet_cau
/give @s trungtang:bua_tran_trung
/give @s trungtang:kiem_tru_ta
/give @s trungtang:than_trung_spawn_egg
/summon zombie ~ ~ ~
/summon zombie ~4 ~ ~
/summon zombie ~8 ~ ~
```

Giết một zombie tại 12:00; hai con còn lại phải chết cách nhau 15 tick, có particle đỏ đen. Làm lại vào giờ xấu bằng `/time set 17000`.

**Để build:** mở [GitHub Actions](https://github.com/thanhkimpham312-code/trung-tang/actions), chọn workflow build xanh mới nhất; tải artifact `trung-tang-1.21.11`, giải nén và đưa file `.jar` vào thư mục `mods` của Minecraft Java 1.21.11 chạy Fabric Loader + Fabric API.

**Lưu ý:** build thành công không đồng nghĩa đã kiểm tra gameplay trong Minecraft. Khi TPS thấp hơn 20, khoảng thời gian thực giữa các lần chết có thể dài hơn 0,75 giây. Phạm vi 50 block đã được tính theo khoảng cách 3D.

Các nguồn truyền thuyết và phác thảo thiết kế: [Thần Trùng](docs/THAN-TRUNG.md).
