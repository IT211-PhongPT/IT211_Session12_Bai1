# BÀI TẬP 1 – AOP: Ghi log tự động cho BookController

## Cấu trúc project

```
aop-books/
├── pom.xml
├── AopBooks_Postman_Collection.json        ← Postman collection
└── src/main/java/com/example/aopbooks/
    ├── AopBooksApplication.java
    ├── model/
    │   └── Book.java                       ← id, title, author, price
    ├── controller/
    │   └── BookController.java             ← REST CRUD endpoints
    ├── service/
    │   └── BookService.java                ← Business logic (ArrayList)
    └── aspect/
        └── LoggingAspect.java              ← @Before / @AfterReturning / @Around
```

## Chạy project

```bash
# Yêu cầu: Java 17+, Maven 3.8+
mvn spring-boot:run
```
Server chạy tại: http://localhost:8080

## API Endpoints

| Method | Endpoint           | Mô tả                  | Status OK    | Lỗi |
|--------|--------------------|------------------------|--------------|-----|
| GET    | /api/books         | Lấy tất cả sách        | 200 OK       | –   |
| GET    | /api/books/{id}    | Lấy sách theo ID       | 200 OK       | 404 |
| POST   | /api/books         | Thêm sách mới          | 201 Created  | 400 |
| PUT    | /api/books/{id}    | Cập nhật toàn bộ       | 200 OK       | 404 |
| DELETE | /api/books/{id}    | Xóa sách               | 204 No Content| 404|

## AOP – LoggingAspect

### Bước 1: @Before – Controller
Ghi log **trước** khi method controller chạy.
```
╔══════════════════════════════════════════════════════════
║ [BEFORE] Gọi method : BookController.getBookById(Long)
║ [BEFORE] Tham số    : [1]
╚══════════════════════════════════════════════════════════
```

### Bước 2: @AfterReturning – Service
Ghi log **sau khi** method service trả về thành công.
```
┌──────────────────────────────────────────────────────────
│ [AFTER_RETURNING] Method hoàn thành : BookService.findById(Long)
│ [AFTER_RETURNING] Kết quả trả về    : Optional[Book(id=1, ...)]
└──────────────────────────────────────────────────────────
```

### Bước 3: @Around – Controller (đo thời gian)
Bao quanh method controller để đo execution time.
```
▶ [AROUND] Bắt đầu thực thi : BookController.getBookById(Long)
◀ [AROUND] Kết thúc thực thi : BookController.getBookById(Long) | Thời gian: 3 ms
```

## Import Postman Collection

1. Mở Postman → Import → chọn file `AopBooks_Postman_Collection.json`
2. Collection variable `baseUrl` mặc định là `http://localhost:8080`
3. Chạy từng request theo thứ tự 1–9
