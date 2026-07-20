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
SWD392-Trungvkhe186759
├── src
│   ├── app
│   │   └── Main.java
│   ├── model
│   │   └── Task.java
│   ├── view
│   │   └── TaskManagementView.java
│   ├── controller
│   │   └── TaskController.java
│   ├── service
│   │   └── TaskService.java
│   └── repository
│       ├── TaskRepository.java
│       └── InMemoryTaskRepository.java
├── SWD392_Reports
│   └── Course-Project-Report.docx
├── run.bat
├── build.xml
├── manifest.mf
├── README.md
└── .gitignore
```

### Trách nhiệm các package

- `app`: khởi động chương trình và kết nối các thành phần.
- `model`: biểu diễn dữ liệu công việc.
- `view`: nhập dữ liệu và hiển thị kết quả trên console.
- `controller`: điều phối yêu cầu giữa View và Service.
- `service`: xử lý nghiệp vụ và kiểm tra dữ liệu.
- `repository`: quản lý danh sách công việc trong bộ nhớ.

### Chạy chương trình

Mở repository bằng Visual Studio 2026 và chạy file `run.bat` để khởi động chương trình.
