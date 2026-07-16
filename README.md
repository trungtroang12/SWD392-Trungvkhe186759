# SWD392-Trungvkhe186759

## Quản Lý Công Việc Dự Án CCRM (J1.S.P0071)

Ứng dụng console Java được tổ chức theo kiến trúc MVC, bổ sung Service và Repository để tách biệt giao diện, điều phối, nghiệp vụ và lưu trữ dữ liệu.

### Chức năng

- Thêm công việc.
- Xóa công việc theo ID.
- Hiển thị danh sách công việc theo ID tăng dần.
- Thoát chương trình.

### Cấu trúc source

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
```

### Luồng phụ thuộc

```text
Main -> TaskController -> TaskService -> TaskRepository
                  |
                  +-------------> TaskManagementView
```

### Chạy bằng Visual Studio Code

Yêu cầu:

- JDK 17.
- Visual Studio Code.
- Extension Pack for Java của Microsoft.

Mở thư mục repository trong Visual Studio Code, sau đó mở `src/app/Main.java` và chọn **Run Java**. Repository đã có cấu hình `.vscode/launch.json`, vì vậy cũng có thể nhấn `F5` và chọn **Run Task Management**.

### Biên dịch và chạy bằng terminal

Từ thư mục gốc của repository:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out app.Main
```
