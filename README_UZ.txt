LIBRARY MANAGEMENT SYSTEM — 2-LOYIHA

Texnologiyalar:
- Java 21
- Spring Boot 3.5.6
- Spring Web / REST API
- Spring Data JPA / Hibernate
- PostgreSQL
- Lombok
- Validation
- Stream API
- Exception Handling

ISHGA TUSHIRISH:
1. ZIP faylni Extract qiling.
2. IntelliJ IDEA -> Open -> library-management papkasini tanlang.
3. Maven yuklanishini kuting.
4. PostgreSQL'da library_db nomli database yarating.
5. src/main/resources/application.properties ichida username va passwordni tekshiring.
6. Java 21 tanlanganini tekshiring.
7. LibraryManagementApplication ni ishga tushiring.

MUHIM:
application.properties ichidagi spring.datasource.password=123 qiymatini
o'zingizning PostgreSQL parolingizga almashtiring.

POSTMAN API'LARI:

AUTHOR:
POST   http://localhost:8080/api/authors
GET    http://localhost:8080/api/authors
GET    http://localhost:8080/api/authors/1
PUT    http://localhost:8080/api/authors/1
DELETE http://localhost:8080/api/authors/1

POST author JSON:
{
  "fullName": "Abdulla Qodiriy",
  "country": "Uzbekistan"
}

BOOK:
POST   http://localhost:8080/api/books?authorId=1
GET    http://localhost:8080/api/books
GET    http://localhost:8080/api/books/1
PUT    http://localhost:8080/api/books/1?authorId=1
DELETE http://localhost:8080/api/books/1
GET    http://localhost:8080/api/books/search?title=O'tkan
GET    http://localhost:8080/api/books/dto

POST book JSON:
{
  "title": "O'tkan kunlar",
  "isbn": "978-9943-000-01-1",
  "publishYear": 1926,
  "availableCopies": 5
}

BOOK LOAN:
POST http://localhost:8080/api/loans/borrow?bookId=1&borrowerName=Ali&borrowerEmail=ali@gmail.com
GET  http://localhost:8080/api/loans
PUT  http://localhost:8080/api/loans/1/return

ISH TARTIBI:
1. Avval muallif yarating.
2. Muallif ID raqamini olib, shu ID bilan kitob yarating.
3. Kitobni ijaraga berish uchun borrow endpointini chaqiring.
4. Kitob qaytarilganda return endpointini chaqiring.
5. Ijara berilganda availableCopies bittaga kamayadi; qaytarilganda bittaga ortadi.

Eslatma:
Bu loyiha o'quv maqsadida sodda tuzilgan. Spring Security va qo'shimcha
kengaytmalarni keyingi bosqichda alohida qo'shamiz.
