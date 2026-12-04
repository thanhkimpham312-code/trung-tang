# TRÙNG TANG — Minecraft Java Fabric 1.21.11

**Phiên bản v0.8.4 · bản thử nghiệm.** Mod kinh dị dân gian Việt Nam; quái vật, sức mạnh và nghi lễ trong game đều là yếu tố hư cấu.

## 1. Giờ xấu quyết định thời điểm bắt đầu

- **Chỉ người chơi giết một sinh vật trong giờ xấu** mới có thể khởi tạo chuỗi Trùng Tang. Các giờ xấu mặc định: **23:00–01:59** và **03:00–04:59** theo đồng hồ Minecraft.
- Chỉ khởi tạo khi có ít nhất một mob **cùng loài (cùng EntityType) trong bán kính hình cầu 50 block**.
- Mob được đánh dấu bằng UUID và xáo trộn thứ tự. **Mỗi nạn nhân chết sau 15 tick (0,75 giây tại 20 TPS)**, lần lượt từng con, kèm **particle đen (khói) và đỏ**.
- **Sau khi kích hoạt, chuỗi không phụ thuộc giờ:** dù đồng hồ sang giờ bình thường, các mob đã đánh dấu vẫn lần lượt chết. Nếu một nạn nhân đang ở chunk chưa tải, chuỗi sẽ chờ cho tới khi mob được tải lại, không bỏ sót mục tiêu còn sống.
- Thông báo màu đỏ: **TRÙNG TANG, cả gia đình chết từng người một**.
- Sau **mỗi 5 lần kích hoạt có đánh dấu nạn nhân** trong cùng chiều không gian, Thần Trùng xuất hiện gần player khởi phát.
- Đồng hồ góc trên phải chỉ hiện `HH:mm`: trắng bình thường và **đỏ** trong giờ xấu.
- Trùng Tang chỉ ghi nhớ các chuỗi trong RAM máy chủ ở bản thử nghiệm này; tắt server giữa chuỗi sẽ mất dữ liệu chờ.

## 2. Thần Trùng — ngoại hình cũ với cánh

- **Model v0.8.4 thu mỏ chim ngắn và nhỏ hơn**, mỏ trên quặp nhẹ, hàm dưới tách ra để lộ khe miệng hé mở; vẫn giữ đầu chim, mũ đỏ, mắt trắng, áo đỏ và hai tay kiểu player (4×12×4) tách biệt với cánh phía sau.
- **Texture 256×256 khôi phục nguyên bản v0.7.0** để giữ màu và nhận diện Thần Trùng cũ. Model mới lấy texture cánh từ các UV lông sẵn có.
- **250 HP**; di chuyển tốc độ 0.30; nếu mục tiêu cách hơn 20 block, boss có thể dịch chuyển lại gần.
- **Cầm hoặc để Bùa Trấn Trùng ở bất kỳ vị trí inventory:** player không bị one-shot, chịu **6 HP sát thương xuyên giáp**. **Không có bùa:** một đòn có thể kết liễu ngay.
- Boss **kháng mọi loại vũ khí khác và vật phóng**. **Kiếm Trừ Tà chỉ gây sát thương lên Thần Trùng khi người đánh có Bùa Trấn Trùng trong inventory hoặc tay phụ** (không cần cầm bùa). Khi có bùa, đòn chém đủ lực gây **10 damage danh nghĩa** (3 + 7 bonus); khi không có bùa, **kiếm không gây sát thương cho boss**. Các quy tắc hồi đòn/crit vanilla vẫn áp dụng. Sát thương môi trường có thể ảnh hưởng.
- **Thần Trùng hoàn toàn miễn nhiễm với hiện tượng Trùng Tang**: không bị đánh dấu, không chết do chuỗi, và việc giết Thần Trùng cũng không tạo chuỗi cùng loài.
- Thần Trùng đang nhắm đến người chơi chết sẽ biến mất và thông báo cái chết do boss bị chặn từ server.

### Bùa Trấn Trùng – dùng bằng chuột phải

- Cầm Bùa Trấn Trùng trên tay, **chuột phải vào không khí hoặc block** để kích hoạt (không cần nhấn giữ). Bùa phát hạt sáng và thông báo xác nhận.
- Bùa giải dấu Trùng Tang cho các mob **trong vòng 24 block**, cứu những nạn nhân chưa chết trong chuỗi đang chạy và xua đuổi mob Trùng Tang thường gần đó. Không làm biến mất boss Thần Trùng thật.
- Bùa chỉ tiêu hao khi giải được lời nguyền/xua tà và không có boss thật ở gần; nếu không có gì để giải, bùa vẫn còn. Bùa nằm trong inventory vẫn bảo vệ player khỏi một đòn chết ngay của boss.

## 3. Kiếm Trừ Tà — icon mới và mô hình cầm tay 3D

- Đe: **Kiếm Gỗ + Huyết Cẩu** → **Kiếm Trừ Tà**, giá 3 cấp XP. Không áp dụng lên vũ khí khác.
- **3 sát thương** với sinh vật thường; **10 sát thương** với cả Trùng Tang lẫn Thần Trùng (đòn chém đủ lực); tốc đánh **1,7**, độ bền **360**.
- **Kiếm Trừ Tà + Bùa Trấn Trùng trong inventory** mới có thể trực tiếp chém Thần Trùng. Chỉ có kiếm mà không có bùa thì boss không mất máu; kiếm thường, kiếm phù phép, cung và nỏ đều bị kháng.
- **Icon Kiếm Trừ Tà mới:** giữ dáng kiếm gỗ Minecraft, thân kiếm bằng gỗ sẫm, có vân gỗ, phù ấn đỏ và dây quấn ở chuôi.
- **Model khi cầm v0.8.0 bám chính xác vào icon 64×64:** 33 khối tạo đường viền đúng theo pixel không trong suốt của texture kiếm gỗ, với chiều dày để tạo cảm giác 3D. Mặt trước/sau sử dụng **chính texture item**, không phải bảng màu/model khác. Trong inventory vẫn hiển thị sprite 2D.

### Kiểm tra ngoại hình theo ảnh mẫu

Lệnh kiểm tra boss: `/summon trungtang:than_trung ~ ~ ~`. Kiểm tra từ **phía trước**: hai tay hình khối liền như player và mỏ đỏ ngắn hơn; nhìn **từ bên hông**: mỏ trên quặp nhẹ, khe miệng mở và hàm dưới tách biệt; nhìn **từ phía sau**: hai cánh nằm lùi sau vai và vỗ độc lập. Trùng Tang thường vẫn dùng model và texture 64×64 riêng, không bị thay đổi theo boss.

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
Thử Thần Trùng ở Survival bằng Kiếm Trừ Tà **khi không có bùa trong inventory**: boss không mất máu. Đặt một Bùa Trấn Trùng vào một ô túi đồ, tiếp tục chém bằng Kiếm Trừ Tà: boss nhận 10 damage danh nghĩa khi đánh đủ lực. Kiếm gỗ vanilla vẫn không gây sát thương lên boss. Kiếm Trừ Tà vẫn gây sát thương cho Trùng Tang bình thường dù không có bùa.

Thử bùa: `/give @s trungtang:bua_tran_trung`, cầm bùa rồi nhấp chuột phải vào không khí và block. Phải thấy hạt sáng và thông báo trong chat. Trong giờ xấu, bắt đầu chuỗi Trùng Tang ở cạnh player rồi nhấp chuột phải để kiểm tra hủy dấu cho các nạn nhân chưa chết.

## 5. Build trên GitHub

Mở [GitHub Actions](https://github.com/thanhkimpham312-code/trung-tang/actions) → **Build Minecraft Fabric Mod** → chọn lần build xanh mới nhất → tải artifact `trung-tang-1.21.11` → giải nén và lấy file `.jar` cài với Minecraft Java 1.21.11, Fabric Loader và Fabric API.

**Chưa kiểm thử trực tiếp gameplay trong Minecraft**; GitHub Actions build thành công chỉ xác nhận mã biên dịch và đóng gói.

[Thông tin hình tượng Thần Trùng](docs/THAN-TRUNG.md) · [Các ý tưởng mở rộng](docs/Y-TUONG-MO-RONG.md)
