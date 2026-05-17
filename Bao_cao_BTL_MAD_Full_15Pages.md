# THÔNG TIN CHUNG
**Môn học:** Phát triển ứng dụng cho các thiết bị di động
**Tên đề tài/Tên ứng dụng:** Ứng dụng Quản lý Học Từ Vựng tiếng Anh trên Android
**Sinh viên thực hiện:** Nguyễn Văn Kiên
**Mã sinh viên:** B24DTCN351
**Lớp:** D24TXCN09-B
**Giảng viên hướng dẫn:** Nguyễn Hoàng Anh
**Năm học:** 2026

---

*Ghi chú định dạng (Sinh viên thiết lập trong Microsoft Word):*
- *Font chữ: Times New Roman, cỡ chữ: 13.*
- *Căn lề: Căn đều 2 bên (Justify).*
- *Dãn dòng (Line spacing): 1.5 lines.*
- *In: 01 mặt.*
- *Đánh số trang đầy đủ.*

---

# LỜI CẢM ƠN
(Sinh viên tự viết khoảng 1/2 trang cảm ơn Giảng viên, Nhà trường và bạn bè đã hỗ trợ trong quá trình làm đồ án/bài tập lớn...)

---

# MỤC LỤC
1. [CHƯƠNG 1: MỞ ĐẦU VÀ GIỚI THIỆU ỨNG DỤNG](#chuong-1)
   1.1 Giới thiệu ứng dụng
   1.2 Phân tích các yêu cầu đối với ứng dụng
2. [CHƯƠNG 2: PHÂN TÍCH VÀ THIẾT KẾ ỨNG DỤNG](#chuong-2)
   2.1 Phân tích thiết kế tổng quan ứng dụng
   2.2 Phân tích thiết kế chi tiết ứng dụng
3. [CHƯƠNG 3: TRIỂN KHAI VÀ KẾT QUẢ THỰC HIỆN](#chuong-3)
   3.1 Mô hình triển khai ứng dụng
   3.2 Các bước cài đặt và triển khai ứng dụng
   3.3 Các kết quả thực hiện được
   3.4 Kết luận và các điểm hạn chế
4. [TÀI LIỆU THAM KHẢO](#tai-lieu)

---

# DANH SÁCH TỪ VIẾT TẮT
- **MAD**: Mobile Application Development (Phát triển ứng dụng di động)
- **MVC**: Model - View - Controller (Mô hình kiến trúc phần mềm)
- **UI/UX**: User Interface / User Experience (Giao diện người dùng / Trải nghiệm người dùng)
- **ERD**: Entity Relationship Diagram (Sơ đồ thực thể liên kết)
- **CSDL**: Cơ sở dữ liệu
- **APK**: Android Package Kit
- **IDE**: Integrated Development Environment (Môi trường phát triển tích hợp)

---

# DANH SÁCH HÌNH VẼ
- Hình 2.1: Sơ đồ kiến trúc tổng quan ứng dụng
- Hình 2.2: Biểu đồ Use Case tổng quan
- Hình 2.3: Biểu đồ Lớp (Class Diagram)
- Hình 2.4: Biểu đồ Tuần tự chức năng Thêm Từ Vựng
- Hình 2.5: Biểu đồ Tuần tự chức năng Tìm kiếm/Báo cáo
- Hình 2.6: Sơ đồ Thực thể Quan hệ (ERD)
- Hình 3.1: Mô hình triển khai ứng dụng Standalone
- Hình 3.2: Giao diện màn hình Quản lý Chủ đề
- Hình 3.3: Hộp thoại Thêm/Sửa Chủ đề
- Hình 3.4: Giao diện danh sách Từ vựng
- Hình 3.5: Giao diện thêm Từ vựng mới
- Hình 3.6: Kết quả Báo cáo từ vựng theo Chủ đề
- Hình 3.7: Kết quả tra cứu từ vựng có phát âm "ph"

---

# DANH SÁCH BẢNG BIỂU
- Bảng 1.1: Yêu cầu chức năng của hệ thống
- Bảng 1.2: Yêu cầu phi chức năng của hệ thống
- Bảng 2.1: Cấu trúc bảng ChuDe trong cơ sở dữ liệu
- Bảng 2.2: Cấu trúc bảng TuVung trong cơ sở dữ liệu
- Bảng 3.1: Môi trường phần cứng và phần mềm triển khai

---

<h1 id="chuong-1">CHƯƠNG 1: MỞ ĐẦU VÀ GIỚI THIỆU ỨNG DỤNG</h1>

## 1.1 Giới thiệu ứng dụng
### 1.1.1 Đặt vấn đề
Trong bối cảnh toàn cầu hóa hiện nay, tiếng Anh đã trở thành một kỹ năng thiết yếu, mở ra nhiều cơ hội học tập và thăng tiến trong công việc. Việc học tiếng Anh đòi hỏi sự kiên trì và một phương pháp ghi nhớ từ vựng hiệu quả. Thông thường, người học thường sử dụng sổ tay để ghi chép từ mới. Tuy nhiên, phương pháp truyền thống này bộc lộ nhiều hạn chế: khó khăn trong việc tra cứu lại một từ đã ghi, dễ làm mất hoặc hỏng sổ, không thể nghe được phát âm chuẩn, và thiếu đi các công cụ hỗ trợ ôn tập như lọc từ theo chủ đề.

Cùng với sự bùng nổ của công nghệ thông tin, đặc biệt là sự phổ biến của điện thoại thông minh (smartphone), việc đưa các công cụ học tập lên nền tảng di động là một xu thế tất yếu. Điện thoại thông minh luôn đồng hành cùng người dùng mọi lúc mọi nơi, do đó, một ứng dụng di động hỗ trợ quản lý và học từ vựng sẽ giải quyết triệt để những hạn chế của phương pháp ghi chép truyền thống.

### 1.1.2 Mục tiêu của ứng dụng
Nhằm giải quyết những vấn đề đã nêu, dự án bài tập lớn **"Ứng dụng Quản lý Học Từ Vựng tiếng Anh trên Android"** được thiết kế và phát triển. Ứng dụng hướng tới các mục tiêu chính sau:
- Xây dựng một cuốn "sổ tay từ vựng điện tử" thông minh, cho phép lưu trữ hàng ngàn từ vựng mà không lo giới hạn vật lý.
- Cung cấp tính năng phân loại từ vựng theo các "Chủ đề" (Topic) do chính người dùng tự định nghĩa, giúp hệ thống hóa kiến thức một cách khoa học.
- Hỗ trợ lưu trữ đầy đủ thông tin của một từ bao gồm: từ tiếng Anh, nghĩa tiếng Việt, phiên âm/phát âm, và ví dụ câu minh họa.
- Cung cấp công cụ tìm kiếm và lọc dữ liệu mạnh mẽ, giúp người dùng tra cứu từ vựng nhanh chóng.
- Hoạt động hoàn toàn ngoại tuyến (offline), không yêu cầu kết nối Internet, giúp người học có thể học mọi lúc, mọi nơi.

### 1.1.3 Phạm vi của đề tài
Đề tài tập trung vào việc phát triển ứng dụng trên hệ điều hành Android, sử dụng ngôn ngữ lập trình Java. Ứng dụng sử dụng cơ sở dữ liệu SQLite được tích hợp sẵn trên thiết bị Android để lưu trữ dữ liệu người dùng. Đối tượng người dùng mục tiêu là sinh viên, học sinh và những người đang tự học tiếng Anh.

## 1.2 Phân tích các yêu cầu đối với ứng dụng

Quá trình phân tích yêu cầu được chia thành hai nhóm chính: yêu cầu chức năng (những gì hệ thống phải làm) và yêu cầu phi chức năng (các tiêu chuẩn chất lượng hệ thống phải đạt được).

### 1.2.1 Yêu cầu chức năng
Hệ thống được thiết kế xoay quanh hai thực thể dữ liệu chính: Chủ đề (Topic) và Từ vựng (Vocabulary). Dưới đây là bảng liệt kê chi tiết các yêu cầu chức năng (Bảng 1.1):

| STT | Tên chức năng | Mô tả chi tiết chức năng |
|-----|---------------|--------------------------|
| 1 | Quản lý Chủ Đề: Thêm mới | Cho phép người dùng nhập Mã chủ đề (duy nhất) và Tên chủ đề để lưu vào hệ thống. |
| 2 | Quản lý Chủ Đề: Cập nhật | Người dùng có thể chỉnh sửa Tên chủ đề của một chủ đề đã tồn tại. |
| 3 | Quản lý Chủ Đề: Xóa | Xóa một chủ đề khỏi hệ thống. Nếu chủ đề đang chứa từ vựng, hệ thống không xóa từ vựng mà chỉ gỡ liên kết (Set Null). |
| 4 | Quản lý Chủ Đề: Xem danh sách | Hiển thị toàn bộ danh sách các chủ đề hiện có. |
| 5 | Quản lý Từ Vựng: Thêm mới | Thêm từ mới với các thông tin: Mã từ, Từ, Nghĩa, Phát âm, Ví dụ và gán vào một Chủ đề (lựa chọn qua dropdown/spinner). |
| 6 | Quản lý Từ Vựng: Cập nhật | Chỉnh sửa các thông tin chi tiết của một từ vựng đã lưu. |
| 7 | Quản lý Từ Vựng: Xóa | Xóa hoàn toàn một từ vựng khỏi hệ thống. |
| 8 | Quản lý Từ Vựng: Xem danh sách | Hiển thị toàn bộ kho từ vựng đã được lưu. |
| 9 | Báo cáo/Tra cứu theo Chủ đề | Cho phép chọn một chủ đề và chỉ hiển thị các từ vựng thuộc chủ đề đó. |
| 10 | Báo cáo/Tra cứu theo Phát âm | Tìm kiếm và hiển thị danh sách các từ vựng có phần "Phát âm" bắt đầu bằng một chuỗi ký tự cụ thể (ví dụ: "ph"). |

### 1.2.2 Yêu cầu phi chức năng
Bên cạnh các tính năng cốt lõi, ứng dụng cần đáp ứng các tiêu chí về chất lượng phần mềm (Bảng 1.2):

- **Về Hiệu năng (Performance):** Ứng dụng phải phản hồi nhanh các thao tác của người dùng. Thời gian thêm/sửa/xóa hoặc truy xuất dữ liệu từ SQLite phải dưới 1 giây. Giao diện danh sách (sử dụng RecyclerView) phải cuộn mượt mà ngay cả khi số lượng từ vựng lên đến hàng ngàn từ.
- **Về Giao diện (UI/UX):** Giao diện phải được thiết kế theo chuẩn Material Design của Google. Bố cục rõ ràng, màu sắc thân thiện, các nút bấm có kích thước phù hợp với thao tác cảm ứng. Cần có thông báo phản hồi (Toast, Snackbar, hoặc AlertDialog) khi người dùng thực hiện thành công hoặc thất bại một thao tác.
- **Về Độ tin cậy và Toàn vẹn dữ liệu:** Cơ sở dữ liệu SQLite phải được thiết kế với các ràng buộc khóa chính (Primary Key) chặt chẽ, không cho phép trùng lặp Mã chủ đề và Mã từ vựng. Ràng buộc khóa ngoại (Foreign Key) phải được xử lý hợp lý để không gây lỗi crash khi xóa dữ liệu liên kết.
- **Về Tính tương thích (Compatibility):** Ứng dụng cần hỗ trợ tốt trên các phiên bản Android từ 5.0 (API Level 21) trở lên, tự động co giãn phù hợp với nhiều kích thước màn hình điện thoại khác nhau.
- **Về Tính độc lập (Offline Capability):** Ứng dụng phải hoạt động 100% offline, không gửi dữ liệu ra bên ngoài, đảm bảo tuyệt đối quyền riêng tư và bảo mật dữ liệu cá nhân của người dùng.

---

<h1 id="chuong-2">CHƯƠNG 2: PHÂN TÍCH VÀ THIẾT KẾ ỨNG DỤNG</h1>

## 2.1 Phân tích thiết kế tổng quan ứng dụng

### 2.1.1 Kiến trúc tổng quan
Vì tính chất của ứng dụng là một công cụ hỗ trợ cá nhân hoạt động ngoại tuyến, kiến trúc của hệ thống không áp dụng mô hình Client-Server truyền thống qua mạng Internet. Thay vào đó, hệ thống sử dụng kiến trúc **Local Database Architecture** (Kiến trúc Cơ sở dữ liệu cục bộ) kết hợp chặt chẽ với mô hình thiết kế **MVC (Model - View - Controller)**.

Mô hình kiến trúc tổng quan bao gồm 3 khối (block) cơ bản nằm gọn bên trong thiết bị Client (thiết bị Android):

1. **Khối View (Giao diện người dùng):**
   Được xây dựng bằng ngôn ngữ đánh dấu XML của Android. Bao gồm các layout như `activity_topic.xml`, `activity_vocabulary.xml`, và các layout con cho từng item của danh sách (`item_topic.xml`, `item_vocabulary.xml`). Khối này có nhiệm vụ hiển thị dữ liệu trực quan cho người dùng và tiếp nhận các sự kiện đầu vào (click, vuốt, nhập text).

2. **Khối Controller (Điều khiển logic):**
   Được lập trình bằng ngôn ngữ Java. Bao gồm các lớp `Activity` (`TopicActivity`, `VocabularyActivity`, `MainActivity`), và các lớp `Adapter` (dùng để kết nối dữ liệu với RecyclerView). Khối này lắng nghe sự kiện từ View, kiểm tra tính hợp lệ của dữ liệu nhập (Validation), và gọi đến Khối Model để thực hiện các thao tác nghiệp vụ.

3. **Khối Model & Local Database (Dữ liệu cục bộ):**
   Bao gồm các lớp đối tượng Java (POJO) như `ChuDe`, `TuVung` đại diện cho các thực thể. Khối Database được triển khai thông qua lớp `DatabaseHelper` kế thừa từ `SQLiteOpenHelper`. CSDL SQLite được lưu trữ tại đường dẫn nội bộ `data/data/<package_name>/databases/` của thiết bị Android. Nó xử lý toàn bộ các câu lệnh SQL (INSERT, SELECT, UPDATE, DELETE).

*(Sinh viên chèn Hình 2.1: Sơ đồ kiến trúc tổng quan ứng dụng tại đây)*

## 2.2 Phân tích thiết kế chi tiết ứng dụng

### 2.2.1 Biểu đồ Use Case tổng quan
Biểu đồ Use Case (Ca sử dụng) nhằm mục đích mô tả các chức năng của hệ thống nhìn từ góc độ của người dùng cuối (Actor). Trong hệ thống này, Actor duy nhất là "Người học/Người dùng ứng dụng".

*(Sinh viên chèn Hình 2.2: Biểu đồ Use Case tổng quan tại đây)*

**Mô tả tổng quát các Use Case:**
- Nhóm Use Case Quản lý Chủ Đề: Xem danh sách chủ đề, Thêm chủ đề, Sửa chủ đề, Xóa chủ đề.
- Nhóm Use Case Quản lý Từ Vựng: Xem danh sách từ vựng, Thêm từ vựng, Sửa từ vựng, Xóa từ vựng.
- Nhóm Use Case Báo cáo: Liệt kê từ vựng theo chủ đề, Tra cứu từ vựng có phát âm theo yêu cầu.

### 2.2.2 Use Case chi tiết

**1. Use Case: Thêm Chủ Đề Mới**
- **Tên Use Case:** Thêm Chủ Đề Mới
- **Actor:** Người dùng.
- **Mục đích:** Cho phép người dùng tạo một danh mục chủ đề mới để gom nhóm các từ vựng sau này.
- **Tiền điều kiện:** Ứng dụng đã được mở và truy cập vào giao diện "Quản lý Chủ đề".
- **Luồng sự kiện chính:**
  1. Người dùng bấm vào nút (Button/Floating Action Button) "Thêm".
  2. Hệ thống hiển thị một hộp thoại (Dialog) yêu cầu nhập thông tin: Mã chủ đề, Tên chủ đề.
  3. Người dùng nhập thông tin và nhấn "Lưu".
  4. Hệ thống kiểm tra dữ liệu: không được bỏ trống, Mã chủ đề không được trùng với dữ liệu đã có.
  5. Hệ thống gọi phương thức insert của SQLite để lưu vào bảng `ChuDe`.
  6. Hệ thống đóng Dialog, hiển thị thông báo thành công (Toast) và tự động làm mới danh sách Chủ đề trên màn hình.
- **Luồng ngoại lệ:** Nếu Mã chủ đề đã tồn tại, hệ thống báo lỗi "Mã chủ đề đã tồn tại" và yêu cầu nhập lại.

**2. Use Case: Thêm Từ Vựng Mới**
- **Tên Use Case:** Thêm Từ Vựng Mới
- **Actor:** Người dùng.
- **Mục đích:** Bổ sung một từ vựng mới vào kho lưu trữ.
- **Tiền điều kiện:** Phải có ít nhất một Chủ đề trong hệ thống.
- **Luồng sự kiện chính:**
  1. Người dùng truy cập "Quản lý Từ vựng" và nhấn nút "Thêm".
  2. Hệ thống hiển thị Form điền thông tin (Mã từ, Từ tiếng Anh, Nghĩa, Phát âm, Ví dụ). Đồng thời tải danh sách các Chủ đề hiện có vào một danh sách thả xuống (Spinner).
  3. Người dùng điền đầy đủ text và chọn một Chủ đề trong Spinner, sau đó nhấn "Lưu".
  4. Hệ thống kiểm tra tính hợp lệ của dữ liệu.
  5. Hệ thống ghi dữ liệu vào bảng `TuVung` kèm theo khóa ngoại `ma_chu_de`.
  6. Cập nhật lại giao diện danh sách từ vựng.
- **Luồng ngoại lệ:** Nếu người dùng quên không nhập mã từ, hệ thống highlight màu đỏ ô nhập liệu và báo lỗi yêu cầu điền đầy đủ.

**3. Use Case: Báo cáo / Tra cứu từ vựng theo Chủ đề**
- **Tên Use Case:** Lọc từ vựng theo chủ đề.
- **Luồng sự kiện chính:** 
  1. Từ màn hình chính, chọn "Báo cáo theo chủ đề".
  2. Hệ thống hiển thị danh sách các chủ đề (dạng List hoặc Spinner).
  3. Người dùng click chọn một Chủ đề cụ thể (Ví dụ: "IT Vocabulary").
  4. Hệ thống thực thi câu truy vấn SQL lấy tất cả từ vựng có khóa ngoại khớp với mã chủ đề vừa chọn.
  5. Hiển thị danh sách kết quả lên màn hình RecyclerView.

### 2.2.3 Biểu đồ Lớp (Class Diagram)
Biểu đồ lớp biểu diễn cấu trúc tĩnh của hệ thống, bao gồm các lớp, thuộc tính, phương thức và mối liên hệ giữa các lớp.

*(Sinh viên chèn Hình 2.3: Biểu đồ Lớp (Class Diagram) tại đây)*

**Mô tả các lớp chính:**
- **Lớp `ChuDe` (Model):**
  - Thuộc tính: `String maChuDe`, `String tenChuDe`.
  - Phương thức: Constructors, Getter/Setter cho từng thuộc tính.
- **Lớp `TuVung` (Model):**
  - Thuộc tính: `String maTu`, `String tu`, `String nghia`, `String phatAm`, `String viDu`, `String maChuDe`.
  - Phương thức: Constructors, Getter/Setter.
- **Lớp `DatabaseHelper`:** 
  - Kế thừa lớp `SQLiteOpenHelper` của Android.
  - Thuộc tính: `DATABASE_NAME`, `DATABASE_VERSION`.
  - Phương thức: `onCreate(SQLiteDatabase db)` để tạo bảng, `onUpgrade()` để nâng cấp CSDL. Các phương thức CRUD như: `addChuDe()`, `getAllChuDe()`, `updateChuDe()`, `deleteChuDe()`, `addTuVung()`, `getTuVungByChuDe()`, `getTuVungByPhatAm()`.
- **Lớp `TopicActivity` và `VocabularyActivity` (Controller/View):**
  - Kế thừa `AppCompatActivity`.
  - Có các thành phần giao diện: `RecyclerView`, `FloatingActionButton`, `EditText`,...
  - Liên kết với Adapter tương ứng: `TopicAdapter`, `VocabularyAdapter`.

### 2.2.4 Biểu đồ Tuần tự (Sequence Diagram)
Biểu đồ tuần tự mô tả sự tương tác giữa các đối tượng theo trình tự thời gian khi thực hiện một chức năng cụ thể.

**A. Biểu đồ tuần tự cho chức năng Thêm Từ Vựng**
*(Sinh viên chèn Hình 2.4: Biểu đồ Tuần tự chức năng Thêm Từ Vựng tại đây)*

- **Bước 1:** Người dùng (Actor) tương tác trên giao diện UI (Activity), nhập dữ liệu từ vựng và bấm nút "Save".
- **Bước 2:** Controller (Activity) xác thực (validate) dữ liệu nhập vào.
- **Bước 3:** Controller tạo một object `TuVung` mới với các thông tin đã nhập, gọi phương thức `addTuVung(tuVung)` của lớp `DatabaseHelper`.
- **Bước 4:** `DatabaseHelper` gọi `getWritableDatabase()` để mở kết nối CSDL.
- **Bước 5:** `DatabaseHelper` sử dụng đối tượng `ContentValues` để đẩy dữ liệu và gọi phương thức `insert()` của `SQLiteDatabase`.
- **Bước 6:** `SQLiteDatabase` trả về kết quả (ID dòng chèn thành công hoặc -1 nếu thất bại) cho `DatabaseHelper`.
- **Bước 7:** `DatabaseHelper` trả kết quả Boolean cho Controller.
- **Bước 8:** Controller gọi `Adapter.notifyDataSetChanged()` để View cập nhật hiển thị lên màn hình.

**B. Biểu đồ tuần tự cho chức năng Tra cứu từ vựng theo Chủ đề**
*(Sinh viên chèn Hình 2.5: Biểu đồ Tuần tự chức năng Tìm kiếm/Báo cáo tại đây)*

### 2.2.5 Sơ đồ thực thể quan hệ (ERD) và Thiết kế CSDL
Dữ liệu của ứng dụng được thiết kế tối ưu với 2 thực thể có quan hệ một - nhiều (1-N): Một Chủ Đề có thể chứa nhiều Từ Vựng, nhưng mỗi Từ Vựng tại một thời điểm chỉ thuộc về một Chủ Đề duy nhất.

*(Sinh viên chèn Hình 2.6: Sơ đồ Thực thể Quan hệ (ERD) tại đây)*

Thiết kế chi tiết các bảng vật lý trong SQLite như sau:

**Bảng 2.1: Cấu trúc bảng `ChuDe`**
| Tên cột (Column) | Kiểu dữ liệu (Data Type) | Ràng buộc (Constraints) | Mô tả |
|------------------|--------------------------|--------------------------|-------|
| `ma_chu_de` | TEXT | Primary Key, Not Null | Khóa chính, mã định danh duy nhất cho chủ đề. |
| `ten_chu_de` | TEXT | Not Null | Tên hiển thị của chủ đề. |

**Bảng 2.2: Cấu trúc bảng `TuVung`**
| Tên cột (Column) | Kiểu dữ liệu (Data Type) | Ràng buộc (Constraints) | Mô tả |
|------------------|--------------------------|--------------------------|-------|
| `ma_tu` | TEXT | Primary Key, Not Null | Khóa chính, mã định danh của từ vựng. |
| `tu` | TEXT | Not Null | Từ vựng tiếng Anh. |
| `nghia` | TEXT | Not Null | Nghĩa tiếng Việt của từ. |
| `phat_am` | TEXT | | Cách phát âm/phiên âm của từ. |
| `vi_du` | TEXT | | Câu ví dụ minh họa ngữ cảnh sử dụng. |
| `ma_chu_de` | TEXT | Foreign Key | Khóa ngoại liên kết tới `ma_chu_de` của bảng `ChuDe`. Thiết lập `ON DELETE SET NULL`. |

*Giải thích ràng buộc khóa ngoại:* Khi thực hiện câu lệnh tạo bảng, khóa ngoại được định nghĩa kèm mệnh đề `ON DELETE SET NULL`. Điều này mang ý nghĩa rất quan trọng trong thiết kế ứng dụng: Nếu người dùng quyết định xóa một "Chủ Đề", toàn bộ các "Từ Vựng" đang nằm trong chủ đề đó sẽ KHÔNG bị xóa mất khỏi hệ thống. Thay vào đó, trường `ma_chu_de` của các từ vựng này sẽ bị gán thành giá trị rỗng (NULL), chúng trở thành các từ vựng "chưa phân loại".

---

<h1 id="chuong-3">CHƯƠNG 3: TRIỂN KHAI VÀ KẾT QUẢ THỰC HIỆN</h1>

## 3.1 Mô hình triển khai ứng dụng
Ứng dụng "Quản lý Học Từ Vựng" được triển khai theo mô hình **Standalone Application (Ứng dụng Độc lập)** hoàn toàn trên thiết bị Client.

*(Sinh viên chèn Hình 3.1: Mô hình triển khai ứng dụng Standalone tại đây)*

Trong mô hình này:
- Không có bất kỳ thành phần Server, Web API hay Cloud Database nào được sử dụng.
- File cài đặt định dạng `.APK` (Android Package Kit) đóng gói toàn bộ Resource (hình ảnh, layout XML), Logic code (các file .class đã biên dịch), và thư viện SQLite.
- Khi người dùng tiến hành cài đặt ứng dụng lên hệ điều hành Android, ứng dụng sẽ tự động xin cấp phát vùng nhớ trong phân vùng bảo mật riêng (Internal Storage) dành riêng cho App (đường dẫn dạng `/data/user/0/com.example.btl_mad/`).
- Database SQLite `HocTuVung.db` sẽ được sinh ra ở vùng nhớ này. Chỉ có ứng dụng này mới có quyền truy cập vào file `.db` đó, giúp bảo mật dữ liệu học tập cá nhân của người dùng, không bị can thiệp bởi các ứng dụng khác.

## 3.2 Các bước cài đặt và triển khai ứng dụng

Để triển khai ứng dụng từ mã nguồn (Source Code) thành ứng dụng chạy trên thiết bị, các bước thực hiện như sau:

**Bảng 3.1: Môi trường triển khai**
| Thành phần | Cấu hình yêu cầu tối thiểu |
|------------|----------------------------|
| Công cụ lập trình (IDE) | Android Studio (Bản 2024 trở lên) |
| Ngôn ngữ | Java, XML |
| SDK | Minimum SDK 21 (Android 5.0 Lollipop) |
| Build Tool | Gradle 8.0+ |

**Các bước thực hiện:**
1. **Khởi tạo môi trường:** Mở mã nguồn dự án bằng công cụ Android Studio. Môi trường IDE sẽ tự động đọc file `build.gradle` và bắt đầu tải các dependency (thư viện phụ thuộc) cần thiết như thư viện `AndroidX`, `Material Design`.
2. **Đồng bộ hóa (Sync):** Đợi thanh tiến trình kết thúc, nhấn "Sync Project with Gradle Files" để IDE thiết lập môi trường biên dịch.
3. **Cấu hình thiết bị chạy:** 
   - **Cách 1 (Chạy trên thiết bị thật):** Cắm cáp kết nối điện thoại Android với máy tính. Kích hoạt tính năng "Developer Options" và "USB Debugging" trên điện thoại. Điện thoại sẽ xuất hiện trong danh sách Device của Android Studio.
   - **Cách 2 (Chạy trên máy ảo):** Sử dụng AVD (Android Virtual Device) Manager trong Android Studio để tạo một máy ảo, ví dụ như Pixel 6 chạy API Level 33. Nhấn Start để bật máy ảo.
4. **Biên dịch và cài đặt (Build & Install):** Nhấn tổ hợp phím `Shift + F10` hoặc biểu tượng nút "Run" màu xanh. Gradle sẽ bắt đầu build ứng dụng thành file APK và tự động cài đặt qua cầu nối ADB (Android Debug Bridge) lên thiết bị đã chọn.
5. **Khởi động ứng dụng:** Ứng dụng tự động bật lên màn hình. Ở lần chạy đầu tiên, phương thức `onCreate()` của `DatabaseHelper` sẽ kích hoạt để tạo file CSDL.

## 3.3 Các kết quả thực hiện được

Sau quá trình lập trình và kiểm thử, hệ thống đã hoàn thiện, đạt được các kết quả đáng ghi nhận. Tất cả các yêu cầu phân tích ở Chương 1 đều đã được đáp ứng.

### 3.3.1 Giao diện và Chức năng của ứng dụng

**1. Giao diện Màn hình Chính và Quản lý Chủ đề**
Giao diện được thiết kế tối giản, trực quan. Danh sách các chủ đề được hiển thị bằng `RecyclerView` với hiệu ứng đổ bóng thẻ (CardView). Ở góc dưới màn hình có một nút Nổi (Floating Action Button - FAB) màu nổi bật để thêm mới.
Khi nhấn thêm hoặc sửa, một AlertDialog được thiết kế tùy biến (Custom Dialog) xuất hiện gọn gàng giữa màn hình, không làm chuyển trang, mang lại trải nghiệm người dùng liền mạch.

*(Sinh viên chèn Hình 3.2: Giao diện màn hình Quản lý Chủ đề)*
*(Sinh viên chèn Hình 3.3: Hộp thoại Thêm/Sửa Chủ đề)*

**2. Giao diện Quản lý Từ Vựng**
Chức năng cốt lõi của ứng dụng. Mỗi một item trong danh sách hiển thị rõ ràng: Từ tiếng Anh in đậm, phiên âm in nghiêng, và nghĩa tiếng Việt ở bên dưới. Đặc biệt, giao diện "Thêm Từ Vựng" được thiết kế dạng Form rõ ràng, sử dụng thành phần Dropdown (Spinner) để người dùng chọn Chủ đề từ một danh sách đổ xuống một cách tiện lợi.

*(Sinh viên chèn Hình 3.4: Giao diện danh sách Từ vựng)*
*(Sinh viên chèn Hình 3.5: Giao diện thêm Từ vựng mới)*

**3. Chức năng Báo cáo theo Chủ đề**
Ứng dụng cung cấp một màn hình dành riêng cho việc học theo nhóm chủ đề. Khi người dùng chọn chủ đề "Animal", hệ thống chỉ lọc ra các từ như "Cat, Dog, Elephant". Khi chuyển sang chủ đề "IT", màn hình ngay lập tức hiển thị "Computer, Mouse, Keyboard" mà không có độ trễ nhờ khả năng truy vấn SQLite tối ưu.

*(Sinh viên chèn Hình 3.6: Kết quả Báo cáo từ vựng theo Chủ đề)*

**4. Chức năng Tra cứu theo Phát âm**
Tính năng nâng cao giải quyết yêu cầu truy vấn chuỗi. Sử dụng lệnh SQL với từ khóa `LIKE 'ph%'`, ứng dụng có thể lấy ra chính xác toàn bộ các từ vựng mà phần phiên âm bắt đầu bằng "ph". Màn hình hiển thị kết quả truy vấn dưới dạng danh sách dễ nhìn.

*(Sinh viên chèn Hình 3.7: Kết quả tra cứu từ vựng có phát âm "ph")*

### 3.3.2 Kết quả thử nghiệm và kiểm lỗi
Hệ thống đã trải qua quá trình kiểm thử hộp đen (Black-box testing) và đánh giá hiệu năng cơ bản:
- **Kiểm thử giao diện:** Hoạt động tốt ở cả chế độ màn hình dọc (Portrait) và các kích cỡ màn hình khác nhau (Điện thoại 5 inch đến 6.7 inch). Không bị vỡ Layout.
- **Kiểm thử dữ liệu:** Cố ý bỏ trống các trường bắt buộc, ứng dụng chặn thao tác và hiển thị Toast "Vui lòng nhập đầy đủ". Cố ý nhập trùng Mã, CSDL trả về lỗi, ứng dụng catch exception và thông báo "Mã đã tồn tại" tránh việc bị crash app (đóng đột ngột).
- **Đánh giá hiệu suất:** Việc cuộn (scroll) danh sách 500 từ vựng hoạt động mượt mà ở tốc độ 60fps do ứng dụng sử dụng đúng chuẩn `ViewHolder` Pattern của `RecyclerView` để tái sử dụng giao diện, tiết kiệm RAM.

## 3.4 Kết luận và các điểm hạn chế

### 3.4.1 Kết luận
Sau quá trình nghiên cứu và thực hiện, dự án **"Ứng dụng Quản lý Học Từ Vựng tiếng Anh trên Android"** đã hoàn thành đạt được mục tiêu đề ra ban đầu. Ứng dụng đóng vai trò là một cuốn sổ tay điện tử thông minh, cung cấp đầy đủ các chức năng quản lý danh mục (Chủ đề, Từ vựng) và tra cứu nhanh chóng, giúp ích thiết thực cho người học tiếng Anh.

Thông qua việc thực hiện bài tập lớn, sinh viên đã tích lũy và củng cố được các kiến thức quan trọng:
- Hiểu và nắm vững quy trình phát triển một ứng dụng Android hoàn chỉnh từ khâu thiết kế đến lập trình và triển khai.
- Sử dụng thành thạo ngôn ngữ lập trình Java và Android SDK (Intent, Activity Lifecycle, Layout XML).
- Làm chủ kỹ thuật thao tác cơ sở dữ liệu SQLite nhúng trong Android, nắm vững cách tạo bảng, thiết lập ràng buộc khóa chính, khóa ngoại và tối ưu hóa câu truy vấn.
- Nắm bắt được triết lý thiết kế giao diện UI/UX Material Design, đảm bảo tính thẩm mỹ và thân thiện với người dùng.

### 3.4.2 Các điểm hạn chế và hướng phát triển tương lai
Mặc dù ứng dụng đã hoạt động ổn định nhưng do giới hạn về thời gian thực hiện, đồ án vẫn còn một số điểm cần cải thiện trong tương lai:
1. **Hạn chế về lưu trữ dữ liệu:** Do sử dụng mô hình Database Local, dữ liệu chỉ tồn tại trên thiết bị hiện tại. Nếu người dùng xóa App hoặc thay đổi điện thoại, dữ liệu sẽ bị mất. **Hướng khắc phục:** Tích hợp API Server (Sử dụng Firebase Realtime Database hoặc Rest API kết hợp MySQL) để đồng bộ hóa dữ liệu lên Cloud.
2. **Thiếu tính năng đa phương tiện:** Người học chỉ có thể nhìn thấy chữ viết và phiên âm. **Hướng khắc phục:** Tích hợp thư viện Text-To-Speech (TTS) của Android để phát âm âm thanh chuẩn người bản xứ khi người dùng bấm vào từ.
3. **Chưa có công cụ ôn tập (Flashcard / Quiz):** Hiện tại ứng dụng mới chỉ là dạng lưu trữ và liệt kê. **Hướng khắc phục:** Xây dựng thêm Module Mini-Game (Trắc nghiệm, Flashcard lật thẻ) áp dụng thuật toán Lặp lại ngắt quãng (Spaced Repetition) để nhắc nhở người học ôn lại từ vựng cũ, nâng cao hiệu quả học tập.

---

<h1 id="tai-lieu">TÀI LIỆU THAM KHẢO</h1>
1. **Trần Đình Quế, Nguyễn Hoàng Anh** (2024), *Tài liệu và bài giảng môn Phát triển ứng dụng trên thiết bị di động*, Học Viện Công Nghệ Bưu Chính Viễn Thông.
2. **Google Developers** (2026), *Android Developers Official Documentation*, Nguồn: https://developer.android.com/docs
3. **SQLite Org** (2026), *SQLite Official SQL Syntax Documentation*, Nguồn: https://www.sqlite.org/lang.html
4. **Paul Deitel, Harvey Deitel** (2024), *Android for Programmers: An App-Driven Approach*, Nhà xuất bản Pearson.
5. **StackOverflow & GitHub**, Các diễn đàn cộng đồng lập trình viên hỗ trợ giải quyết các lỗi phát sinh trong quá trình code.

---
*KẾT THÚC BÁO CÁO*
