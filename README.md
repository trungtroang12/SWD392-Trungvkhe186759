# SWD392-Trungvkhe186759

## Quản Lý Công Việc Dự Án CCRM (J1.S.P0071)

Ứng dụng console Java được tổ chức theo kiến trúc MVC, kết hợp Service và Repository để tách biệt giao diện, điều phối, nghiệp vụ và lưu trữ dữ liệu.

### Chức năng

- Thêm công việc mới.
- Xóa công việc theo ID.
- Hiển thị danh sách công việc theo ID tăng dần.
- Thoát chương trình.

### Cấu trúc repository

```text
src
├── app
│   └── Main.java
├── model
│   └── Task.java
├── view
│   └── TaskManagementView.java
├── controller
│   └── TaskController.java
├── service
│   └── TaskService.java
└── repository
    ├── TaskRepository.java
    └── InMemoryTaskRepository.java
.gitignore
README.md
build.xml
manifest.mf
J1.S.P0071.docx
```

### Trách nhiệm các package

- `app`: khởi động chương trình và kết nối các thành phần.
- `model`: biểu diễn dữ liệu công việc.
- `view`: nhập dữ liệu và hiển thị kết quả trên console.
- `controller`: điều phối yêu cầu giữa View và Service.
- `service`: xử lý nghiệp vụ và kiểm tra dữ liệu.
- `repository`: quản lý danh sách công việc trong bộ nhớ.

### Chạy chương trình

Mở repository bằng Visual Studio Code, mở `src/app/Main.java` và chọn **Run Java**.

Cũng có thể biên dịch và chạy bằng terminal:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out app.Main
```

Hoặc sử dụng Apache Ant:

```powershell
ant run
```
