# TRÙNG TANG — Minecraft Java Fabric 1.21.11

**Phiên bản v0.6.0 · bản thử nghiệm.** Mod kinh dị dân gian Việt Nam; quái vật, sức mạnh và nghi lễ trong game đều là yếu tố hư cấu.

## 1. Giờ xấu quyết định thời điểm bắt đầu

- **Chỉ người chơi giết một sinh vật trong giờ xấu** mới có thể khởi tạo chuỗi Trùng Tang. Các giờ xấu mặc định: **23:00–01:59** và **03:00–04:59** theo đồng hồ Minecraft.
- Chỉ khởi tạo khi có ít nhất một mob **cùng loài (cùng EntityType) trong bán kính hình cầu 50 block**.
- Mob được đánh dấu bằng UUID và xáo trộn thứ tự. **Mỗi nạn nhân chết sau 15 tick (0,75 giây tại 20 TPS)**, lần lượt từng con, kèm **particle đen (khói) và đỏ**.
- **Sau khi kích hoạt, chuỗi không phụ thuộc giờ:** dù đồng hồ sang giờ bình thường, các mob đã đánh dấu vẫn lần lượt chết. Nếu một nạn nhân đang ở chunk chưa tải, chuỗi sẽ chờ cho tới khi mob được tải lại, không bỏ sót mục tiêu còn sống.
- Thông báo màu đỏ: **TRÙNG TANG, cả gia đình chết từng người một**.
- Sau **mỗi 5 lần kích hoạt có đánh dấu nạn nhân** trong cùng chiều không gian, Thần Trùng xuất hiện gần player khởi phát.
- Đồng hồ góc trên phải chỉ hiện `HH:mm`: trắng bình thường và **đỏ** trong giờ xấu.
- Trùng Tang chỉ ghi nhớ các chuỗi trong RAM máy chủ ở bản thử nghiệm này; tắt server giữa chuỗi sẽ mất dữ liệu chờ.

## 2. Thần Trùng — quái điểu dữ dằn

- **Model 3D mới** có mắt đỏ sâu, mỏ dài cong kèm hàm phụ, hai nanh lớn, sừng/gai xương, đôi cánh vươn rộng với đầu cánh sắc như lưỡi hái, bàn tay vuốt nhọn, bộ giáp ngực chứa ấn đỏ, đuôi lông nhiều lớp.
- **Texture 128×128** mới: lông quạ đen/xanh than, rìa xương, vết rạn đỏ và mỏ đỏ sẫm.
- **250 HP**; di chuyển tốc độ 0.30; nếu mục tiêu cách hơn 20 block, boss có thể dịch chuyển lại gần.
- **Cầm hoặc để Bùa Trấn Trùng ở bất kỳ vị trí inventory:** player không bị one-shot, chịu **6 HP sát thương xuyên giáp**. **Không có bùa:** một đòn có thể kết liễu ngay.
- Boss **kháng sát thương từ tất cả vũ khí và vật phóng**, kể cả Kiếm Trừ Tà hoặc vũ khí có phù phép. Sát thương môi trường vẫn có thể ảnh hưởng.
- Thần Trùng đang nhắm đến người chơi chết sẽ biến mất và thông báo cái chết do boss bị chặn từ server.

## 3. Kiếm Trừ Tà — icon mới và mô hình cầm tay 3D

- Đe: **Kiếm Gỗ + Huyết Cẩu** → **Kiếm Trừ Tà**, giá 3 cấp XP. Không áp dụng lên vũ khí khác.
- **3 sát thương** với sinh vật thường, **10 sát thương** với Trùng Tang, tốc đánh **1,7**, độ bền **360**.
- **Không gây sát thương cho Thần Trùng** do boss miễn nhiễm mọi loại vũ khí.
- **Icon túi đồ mới:** kiếm khắc ấn đỏ, lưỡi kim loại màu lạnh, hộ thủ đồng và chuôi da đen.
- **Model khi cầm là 3D thực sự**, có lưỡi kiếm có độ dày, hai sống kiếm bạc, rãnh máu đỏ, chuôi có cuốn dây, hộ thủ đồng và hồng ngọc. Item definition tự chọn mô hình 3D khi ở tay người chơi; trong túi đồ dùng icon pixel-art riêng.

## 4. Cách thử giờ xấu và chuyển giờ

```mcfunction
/time set 6000
/summon zombie ~ ~ ~
/summon zombie ~3 ~ ~
/summon zombie ~6 ~ ~
```
Tại **12:00**, giết một zombie sẽ **không** kích hoạt Trùng Tang.

```mcfunction
/time set 17000
/summon zombie ~ ~ ~
/summon zombie ~3 ~ ~
/summon zombie ~6 ~ ~
```
Tại **23:00**, giết một zombie sẽ đánh dấu hai con còn lại và phát thông báo đỏ. **Ngay lập tức đổi giờ sang 12:00 bằng `/time set 6000`: chuỗi đã tạo vẫn phải hoàn tất.** Nếu mob bị dỡ chunk trong quá trình chờ, chuỗi giữ dấu và tiếp tục khi nó được tải lại.

Kiểm tra Kiếm Trừ Tà:
```mcfunction
/give @s minecraft:wooden_sword
/give @s trungtang:huyet_cau
/give @s trungtang:kiem_tru_ta
/give @s trungtang:bua_tran_trung
/give @s trungtang:than_trung_spawn_egg
```
Kiếm Trừ Tà không làm Thần Trùng mất máu khi chém; thử dùng với Trùng Tang để kiểm tra 10 damage.

## 5. Build trên GitHub

Mở [GitHub Actions](https://github.com/thanhkimpham312-code/trung-tang/actions) → **Build Minecraft Fabric Mod** → chọn lần build xanh mới nhất → tải artifact `trung-tang-1.21.11` → giải nén và lấy file `.jar` cài với Minecraft Java 1.21.11, Fabric Loader và Fabric API.

**Chưa kiểm thử trực tiếp gameplay trong Minecraft**; GitHub Actions build thành công chỉ xác nhận mã biên dịch và đóng gói.

[Thông tin hình tượng Thần Trùng](docs/THAN-TRUNG.md) · [Các ý tưởng mở rộng](docs/Y-TUONG-MO-RONG.md)
