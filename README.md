# TRÙNG TANG — Minecraft Java Fabric 1.21.11

**Phiên bản v0.8.0 · bản thử nghiệm.** Mod kinh dị dân gian Việt Nam; quái vật, sức mạnh và nghi lễ trong game đều là yếu tố hư cấu.

## 1. Giờ xấu quyết định thời điểm bắt đầu

- **Chỉ người chơi giết một sinh vật trong giờ xấu** mới có thể khởi tạo chuỗi Trùng Tang. Các giờ xấu mặc định: **23:00–01:59** và **03:00–04:59** theo đồng hồ Minecraft.
- Chỉ khởi tạo khi có ít nhất một mob **cùng loài (cùng EntityType) trong bán kính hình cầu 50 block**.
- Mob được đánh dấu bằng UUID và xáo trộn thứ tự. **Mỗi nạn nhân chết sau 15 tick (0,75 giây tại 20 TPS)**, lần lượt từng con, kèm **particle đen (khói) và đỏ**.
- **Sau khi kích hoạt, chuỗi không phụ thuộc giờ:** dù đồng hồ sang giờ bình thường, các mob đã đánh dấu vẫn lần lượt chết. Nếu một nạn nhân đang ở chunk chưa tải, chuỗi sẽ chờ cho tới khi mob được tải lại, không bỏ sót mục tiêu còn sống.
- Thông báo màu đỏ: **TRÙNG TANG, cả gia đình chết từng người một**.
- Sau **mỗi 5 lần kích hoạt có đánh dấu nạn nhân** trong cùng chiều không gian, Thần Trùng xuất hiện gần player khởi phát.
- Đồng hồ góc trên phải chỉ hiện `HH:mm`: trắng bình thường và **đỏ** trong giờ xấu.
- Trùng Tang chỉ ghi nhớ các chuỗi trong RAM máy chủ ở bản thử nghiệm này; tắt server giữa chuỗi sẽ mất dữ liệu chờ.

## 2. Thần Trùng — quái điểu với đôi cánh lớn

- **Model v0.8.0 bám theo ảnh tham chiếu:** đầu chim xám than, mắt trắng xếch, mỏ đỏ, mũ/khăn đỏ, cổ lông và áo đỏ; nay có **hai cánh quạ 3D dang rộng rõ ràng**, mỗi bên nhiều lớp lông bay và lông dài, có animation vỗ cánh chậm. Không quay lại thiết kế sừng/gai xương fantasy.
- **Texture 256×256** giữ phần mặt/mũ/áo của v0.7.0, bổ sung vùng UV riêng cho cánh đen xám có đường gân và lông lót đỏ sẫm. Đây là thiết kế 3D độc lập cho Minecraft lấy cảm hứng từ ảnh tham chiếu.
- **250 HP**; di chuyển tốc độ 0.30; nếu mục tiêu cách hơn 20 block, boss có thể dịch chuyển lại gần.
- **Cầm hoặc để Bùa Trấn Trùng ở bất kỳ vị trí inventory:** player không bị one-shot, chịu **6 HP sát thương xuyên giáp**. **Không có bùa:** một đòn có thể kết liễu ngay.
- Boss **kháng mọi đòn đánh từ vũ khí khác và vật phóng**. Ngoại lệ duy nhất: **đòn chém cận chiến trực tiếp bằng Kiếm Trừ Tà** được phép gây sát thương. Mức tấn công danh nghĩa khi đánh đầy lực: **10 damage** (kiếm 3 + bonus 7 với boss). Các quy tắc vanilla như hồi đòn/crit vẫn áp dụng. Sát thương môi trường vẫn có thể ảnh hưởng.
- Thần Trùng đang nhắm đến người chơi chết sẽ biến mất và thông báo cái chết do boss bị chặn từ server.

## 3. Kiếm Trừ Tà — icon mới và mô hình cầm tay 3D

- Đe: **Kiếm Gỗ + Huyết Cẩu** → **Kiếm Trừ Tà**, giá 3 cấp XP. Không áp dụng lên vũ khí khác.
- **3 sát thương** với sinh vật thường; **10 sát thương** với cả Trùng Tang lẫn Thần Trùng (đòn chém đủ lực); tốc đánh **1,7**, độ bền **360**.
- **Kiếm Trừ Tà nay là vũ khí duy nhất có thể trực tiếp chém Thần Trùng.** Kiếm thường, kiếm phù phép, cung, nỏ và vật phóng vẫn bị boss kháng.
- **Icon Kiếm Trừ Tà mới:** giữ dáng kiếm gỗ Minecraft, thân kiếm bằng gỗ sẫm, có vân gỗ, phù ấn đỏ và dây quấn ở chuôi.
- **Model khi cầm v0.8.0 bám chính xác vào icon 64×64:** 33 khối tạo đường viền đúng theo pixel không trong suốt của texture kiếm gỗ, với chiều dày để tạo cảm giác 3D. Mặt trước/sau sử dụng **chính texture item**, không phải bảng màu/model khác. Trong inventory vẫn hiển thị sprite 2D.

### Kiểm tra ngoại hình theo ảnh mẫu

Lệnh kiểm tra boss: `/summon trungtang:than_trung ~ ~ ~`. Nhìn từ phía trước, phải thấy **mắt trắng, mỏ đỏ, mũ đỏ, áo đỏ và hai cánh lớn xòe nhiều lớp lông**. Trùng Tang thường vẫn dùng model và texture 64×64 riêng, không bị thay đổi theo boss.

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
Kiếm Trừ Tà giờ gây 10 damage danh nghĩa cho Thần Trùng và Trùng Tang khi đánh đủ lực. Thử chém boss bằng kiếm gỗ vanilla trước (không mất máu), rồi dùng Kiếm Trừ Tà để kiểm tra. Kiểm tra thêm ngoại hình kiếm trong cả inventory và góc nhìn thứ nhất/thứ ba.

## 5. Build trên GitHub

Mở [GitHub Actions](https://github.com/thanhkimpham312-code/trung-tang/actions) → **Build Minecraft Fabric Mod** → chọn lần build xanh mới nhất → tải artifact `trung-tang-1.21.11` → giải nén và lấy file `.jar` cài với Minecraft Java 1.21.11, Fabric Loader và Fabric API.

**Chưa kiểm thử trực tiếp gameplay trong Minecraft**; GitHub Actions build thành công chỉ xác nhận mã biên dịch và đóng gói.

[Thông tin hình tượng Thần Trùng](docs/THAN-TRUNG.md) · [Các ý tưởng mở rộng](docs/Y-TUONG-MO-RONG.md)
