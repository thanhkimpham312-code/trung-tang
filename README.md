# Trùng Tang — Minecraft Java Fabric 1.21.11

**Bản thử nghiệm v0.4.0.** Mod kinh dị lấy cảm hứng từ chuyện kể dân gian Việt Nam. Không khẳng định có hiện tượng siêu nhiên thật.

## Đồng hồ ngày đêm và giờ xấu

- Góc phải trên chỉ hiển thị giờ Minecraft dạng `HH:mm`, màu trắng bình thường và **đỏ** trong giờ xấu.
- Giờ xấu mặc định: **23:00–01:59** và **03:00–04:59**.
- Ngày Minecraft dài 24.000 tick (20 phút thực tế khi server chạy đủ 20 TPS).

## Trùng tang lan theo loài

Khi **người chơi** giết một mob vào giờ xấu, các mob **cùng EntityType trong bán kính hình cầu 50 block** được đánh dấu bằng hiệu ứng phát sáng. Thứ tự chết của chúng được xáo trộn **ngẫu nhiên**. Trước mỗi cái chết, **bóng Thần Trùng mờ** sẽ xuất hiện sau lưng nạn nhân kế tiếp trong khoảng 1,7 giây.

Khoảng cách giữa các cái chết: **10–40 tick**, tương đương **0,5–2 giây ở 20 TPS** (TPS thấp sẽ khiến thời gian thực lâu hơn). Không giết người chơi theo chuỗi này, không kích hoạt chuỗi mới từ các cái chết do hiệu ứng.

Thông báo **màu đỏ** trong chat, đúng nội dung:

> TRÙNG TANG, cả gia đình chết từng người một

## Thần Trùng — boss Thần Nanh Mỏ Đỏ

Ngoại hình **đầu chim, mỏ dài đỏ, có mào và đôi cánh** — tạo hình mới của mod lấy cảm hứng từ một số dị bản về chim thần nanh mỏ đỏ, **không sử dụng tranh/texture của tác giả khác**.

- **250 HP** (125 tim), **10 sát thương** / đòn đánh lên mục tiêu có bùa, tốc độ di chuyển `0.30` (xấp xỉ nhịp chạy nhân vật).
- **Người chơi không có Bùa Trấn Trùng trên tay chính hoặc tay phụ sẽ chết ngay khi bị Thần Trùng đánh trúng.** Áp dụng cho người chơi Survival; không áp dụng Creative/Spectator.
- **Có bùa trên tay**: bỏ hiệu ứng one-shot, boss đánh theo sát thương thường (10). **Không tiêu hao bùa khi boss ở gần** nếu chuột phải.
- Boss **kháng toàn bộ đòn đánh thường**, chỉ nhận sát thương từ vũ khí có phù phép hoặc đã ép **Huyết Cẩu** bằng đe. Vũ khí phủ Huyết Cẩu gây **+50% sát thương lên Thần Trùng và Trùng Tang**.
- Nếu mục tiêu đứng xa hơn **20 block** nhưng gần hơn 70 block, boss có thể **teleport** tới gần người đó sau khoảng thời gian kiểm tra 45 tick. Động tác dịch chuyển tìm khoảng trống bằng logic `randomTeleport`.
- Trong các giờ xấu, mỗi người chơi Survival ở Overworld có một xác suất **1/70 mỗi lần kiểm tra 100 tick** để Thần Trùng xuất hiện truy sát, **tối đa một lần mỗi 24.000 tick**, nếu không có quái vật tương ứng gần đó. Không có boss spawn ngẫu nhiên vào mọi ban đêm như bản cũ.
- Thần Trùng trong chuỗi **bóng mờ** không gây sát thương, không nhận sát thương, tự tan biến sau 34 tick; chỉ cảnh báo ai sắp chết.

## Huyết Cẩu và đe

- Khi **người chơi giết sói/chó Minecraft** (mob `minecraft:wolf`), nó rơi **1 Huyết Cẩu**.
- Mở **đe** → ô trái: **kiếm hoặc rìu**, ô phải: **Huyết Cẩu** → lấy vũ khí đã phủ huyết cẩu ở ô kết quả. Chi phí **3 cấp kinh nghiệm**.
- Một vũ khí chỉ cần phủ một lần, trạng thái lưu bằng `CUSTOM_DATA`, kèm ánh lấp lánh và dòng chú thích.
- Vũ khí phủ Huyết Cẩu gây **gấp 1,5 lần sát thương cơ bản nhận vào** cho hai loại tà ma hiện có. Không tăng sát thương lên mob thường hay người chơi.

## Bùa Trấn Trùng

Chế 2 lá bùa bằng bàn chế tạo: hàng trên có redstone ở giữa; hàng giữa `giấy – hạt vàng – giấy`; hàng dưới redstone ở giữa.

Khi **giữ bùa ở tay chính/tay phụ**, người chơi chống lại cơ chế one-shot của boss. Chuột phải sử dụng bùa để gỡ lời nguyền và xua Trùng Tang trong phạm vi 24 block; **không xua boss thật**, bùa vẫn còn khi boss ở gần để phục vụ chiến đấu.

## Lệnh kiểm tra

```mcfunction
/time set 17000
/give @s trungtang:bua_tran_trung
/give @s trungtang:huyet_cau
/summon trungtang:than_trung ~ ~ ~
/summon trungtang:trung_tang ~ ~ ~
```

- Đặt nhiều zombie cạnh nhau, giết một con vào giờ 23:00 → xuất hiện thông báo đỏ và bóng ma; các con còn lại chết dần sau 0,5–2 giây.
- Vào giờ 12:00 bằng `/time set 6000`, thử tương tự sẽ không kích hoạt.
- Tấn công boss bằng kiếm không phù phép để kiểm tra miễn nhiễm. Sau đó thử kiếm phù phép hoặc kiếm phủ huyết cẩu.
- Huyết Cẩu rơi khi **người chơi** giết sói/chó, không phải khi dùng lệnh `/kill`.

## Build file .jar trên GitHub

1. Vào [Actions](https://github.com/thanhkimpham312-code/trung-tang/actions).
2. Chọn **Build Minecraft Fabric Mod**, mở một lần build **thành công**.
3. Tải artifact `trung-tang-1.21.11`, giải nén và đưa `.jar` vào thư mục mods.
4. Cài Minecraft Java **1.21.11**, Fabric Loader, Fabric API; dùng Java **21**.

**Lưu ý thử nghiệm:** Chưa xác minh chạy thực tế trong game. Các danh sách nguyền rủa và thời gian hồi được lưu trong bộ nhớ server, không duy trì sau khi tắt server. Đây là gameplay hư cấu; các nguồn cho dị bản được ghi ở [Tư liệu hình tượng Thần Trùng](docs/THAN-TRUNG.md).
