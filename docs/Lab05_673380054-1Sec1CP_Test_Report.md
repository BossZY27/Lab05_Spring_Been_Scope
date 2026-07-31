# Lab05 Coffee Menu Service - Test Report

ชื่อ: ภาคิน เมฆสุวรรณ
รหัสนักศึกษา: 673380054-1
Sec: 1 CP

## API Test Results

### 1. GET all coffees

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" http://localhost:8080/coffees
Response:
[{"id":1,"name":"Espresso","price":45.0},{"id":2,"name":"Latte","price":55.0}]
HTTP_STATUS:200

```

### 2. GET coffee by id

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" http://localhost:8080/coffees/1
Response:
{"id":1,"name":"Espresso","price":45.0}
HTTP_STATUS:200

```

### 3. POST create coffee

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" -X POST http://localhost:8080/coffees -H "Content-Type: application/json" -d "{\"name\":\"Cappuccino\",\"price\":60.0}"
Response:
{"id":3,"name":"Cappuccino","price":60.0}
HTTP_STATUS:201

```

### 4. GET after POST

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" http://localhost:8080/coffees
Response:
[{"id":1,"name":"Espresso","price":45.0},{"id":2,"name":"Latte","price":55.0},{"id":3,"name":"Cappuccino","price":60.0}]
HTTP_STATUS:200

```

### 5. PUT update coffee

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" -X PUT http://localhost:8080/coffees/2 -H "Content-Type: application/json" -d "{\"name\":\"Latte\",\"price\":50.0}"
Response:
{"id":2,"name":"Latte","price":50.0}
HTTP_STATUS:200

```

### 6. DELETE coffee

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" -X DELETE http://localhost:8080/coffees/3
Response:

HTTP_STATUS:204

```

### 7. GET after DELETE

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" http://localhost:8080/coffees
Response:
[{"id":1,"name":"Espresso","price":45.0},{"id":2,"name":"Latte","price":50.0}]
HTTP_STATUS:200

```

### 8. Bonus search by name

```text
Command:
curl.exe -s -w "\nHTTP_STATUS:%{http_code}\n" "http://localhost:8080/coffees/search?name=lat"
Response:
[{"id":2,"name":"Latte","price":50.0}]
HTTP_STATUS:200

```

## Discussion

### 1. HTTP method แต่ละตัวต่างกันอย่างไร
GET ใช้ขอข้อมูล เช่น GET /coffees เพื่อดูเมนูทั้งหมด หรือ GET /coffees/1 เพื่อดูเมนู id 1. POST ใช้สร้างข้อมูลใหม่ เช่น POST /coffees เพื่อเพิ่ม Cappuccino. PUT ใช้แก้ไขข้อมูลเดิม เช่น PUT /coffees/2 เพื่อเปลี่ยนราคา Latte. DELETE ใช้ลบข้อมูล เช่น DELETE /coffees/3 เพื่อลบเมนู id 3.

### 2. ทำไมต้องแยก Controller กับ Service
Controller ควรรับ request และส่ง response เท่านั้น ส่วน Service เก็บ logic และจัดการ List<Coffee>. ถ้าโปรแกรมโตขึ้น การแยกชั้นทำให้แก้ business logic ได้ง่าย ทดสอบง่าย และลดโอกาสที่ controller จะรกหรือผูกกับวิธีเก็บข้อมูลมากเกินไป.

### 3. ข้อมูลใน List memory หายไปตอนไหน
ข้อมูลที่เก็บใน List จะหายเมื่อหยุดหรือ restart แอป เพราะไม่ได้บันทึกลงฐานข้อมูลหรือไฟล์ถาวร. ถ้าต้องการให้ข้อมูลไม่หาย ควรใช้ฐานข้อมูล เช่น MySQL, PostgreSQL, H2 หรือบันทึกลง persistent storage.

### 4. Annotation ของ Spring ทำหน้าที่อะไร
@RestController บอกว่า class นี้เป็น REST controller และ response เป็น JSON. @GetMapping/@PostMapping ใช้ map HTTP method กับ path. @PathVariable รับค่าจาก path เช่น id ใน /coffees/{id}. @RequestBody รับ JSON body จาก request แล้วแปลงเป็น object Coffee.
