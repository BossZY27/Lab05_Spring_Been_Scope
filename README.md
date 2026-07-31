# Lab05 Spring Been Scope - Coffee Menu Service

รายวิชา CP353002 - Principles of Software Design and Development

ผู้จัดทำ: ภาคิน เมฆสุวรรณ  
รหัสนักศึกษา: 673380054-1  
Sec: 1 CP

## รายละเอียดโปรเจกต์

โปรเจกต์นี้เป็น REST API สำหรับจัดการเมนูกาแฟ โดยใช้ Java 17, Spring Boot 3.x และ Maven ข้อมูลเก็บไว้ใน `List<Coffee>` ภายใน memory ยังไม่ใช้ฐานข้อมูล

โค้ดแยกเป็น 3 ชั้น:

- `model/Coffee.java` เก็บโครงสร้างข้อมูลเมนูกาแฟ
- `service/CoffeeService.java` เก็บ logic และข้อมูลใน memory
- `controller/CoffeeController.java` รับ HTTP request และเรียกใช้งาน service

## วิธีรัน

```powershell
mvn spring-boot:run
```

หลังจากรันแล้ว API จะอยู่ที่:

```text
http://localhost:8080
```

## Endpoints

| Method | Path | คำอธิบาย |
| --- | --- | --- |
| GET | `/coffees` | ดูเมนูทั้งหมด |
| GET | `/coffees/{id}` | ดูเมนูตาม id |
| POST | `/coffees` | เพิ่มเมนูใหม่ |
| PUT | `/coffees/{id}` | แก้ไขเมนูตาม id |
| DELETE | `/coffees/{id}` | ลบเมนูตาม id |
| GET | `/coffees/search?name=lat` | ค้นหาเมนูตามชื่อ (bonus) |

## ตัวอย่าง curl

### 1. GET เมนูทั้งหมด

```powershell
curl http://localhost:8080/coffees
```

### 2. GET เมนูตาม id

```powershell
curl http://localhost:8080/coffees/1
```

### 3. POST เพิ่มเมนูใหม่

```powershell
curl -X POST http://localhost:8080/coffees -H "Content-Type: application/json" -d "{\"name\":\"Cappuccino\",\"price\":60.0}"
```

### 4. PUT แก้ไขเมนู

```powershell
curl -X PUT http://localhost:8080/coffees/2 -H "Content-Type: application/json" -d "{\"name\":\"Latte\",\"price\":50.0}"
```

### 5. DELETE ลบเมนู

```powershell
curl -X DELETE http://localhost:8080/coffees/3
```

### 6. Bonus: ค้นหาตามชื่อ

```powershell
curl "http://localhost:8080/coffees/search?name=lat"
```

## วิธีทดสอบด้วย Maven

```powershell
mvn test
```

Automated tests อยู่ที่ `src/test/java/com/pakin/coffeemenu/CoffeeControllerTest.java`
