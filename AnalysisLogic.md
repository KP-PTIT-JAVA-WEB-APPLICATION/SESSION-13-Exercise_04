# Phần 1 - Phân tích

## 1. So sánh HQL và Native Query

| Tiêu chí | HQL | Native Query |
|---|---|---|
| Làm việc với | Entity/Object | Bảng và cột Database |
| Cú pháp | Theo Java Object | SQL thuần |
| Phụ thuộc DB | Ít | Cao |
| Tính portable | Cao | Thấp |
| Tự động mapping | Có | Thường phải mapping thủ công |
| Dễ bảo trì | Cao | Thấp |
| Phụ thuộc tên bảng/cột | Không nhiều | Rất nhiều |

---

## 2. HQL hoạt động như thế nào?

HQL (Hibernate Query Language) truy vấn dựa trên:

- Entity
- Thuộc tính Java

thay vì:

- Table
- Column trong Database

Ví dụ HQL:

```java
FROM Medicine m WHERE m.expiryDate < :currentDate
```

Hibernate sẽ tự chuyển sang SQL phù hợp với Database đang dùng.

---

## 3. Vì sao HQL giúp mã nguồn an toàn hơn khi Database thay đổi?

Ví dụ Database đổi tên cột:

```sql
expiry_date
```

thành:

```sql
expired_at
```

Nếu dùng Native SQL:

```sql
SELECT * FROM medicines WHERE expiry_date < NOW()
```

→ Toàn bộ query cũ sẽ lỗi.

---

Trong khi HQL:

```java
FROM Medicine m WHERE m.expiryDate < :currentDate
```

chỉ làm việc với thuộc tính Java:

```java
private LocalDate expiryDate;
```

Hibernate sẽ tự mapping:

| Java Field | Database Column |
|---|---|
| expiryDate | expired_at |

thông qua annotation:

```java
@Column(name = "expired_at")
```

→ Không cần sửa lại HQL.

---

## 4. Vì sao nên truyền tham số bằng `:paramName`?

Ví dụ nguy hiểm:

```java
String hql =
    "FROM Medicine WHERE name = '" + keyword + "'";
```

Có nguy cơ SQL Injection.

Ví dụ hacker nhập:

```text
' OR 1=1 --
```

Query sẽ bị thay đổi logic.

---

Cách an toàn:

```java
FROM Medicine m WHERE m.expiryDate < :currentDate
```

Kết hợp:

```java
query.setParameter("currentDate", date);
```

Hibernate sẽ:

- Escape dữ liệu tự động
- Kiểm tra kiểu dữ liệu
- Ngăn SQL Injection

---

# Kết luận

HQL giúp:

- Làm việc theo hướng đối tượng
- Giảm phụ thuộc Database
- Dễ bảo trì hệ thống
- Hạn chế lỗi khi đổi tên bảng/cột

Nên sử dụng Named Parameter:

```java
:paramName
```

để tăng tính an toàn và tránh SQL Injection.