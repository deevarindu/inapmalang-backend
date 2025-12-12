# inapMalang Backend

REST API untuk marketplace penginapan di Malang.

## Fitur
- Register & Login dengan JWT
- Role-based access (ADMIN, MERCHANT, CUSTOMER)
- CRUD penginapan, review, promosi, sewa, gambar
- Pagination & Search
- Swagger UI otomatis
- CORS & Global Exception Handler

## Cara Menjalankan
1. Pastikan PostgreSQL aktif dan database `inapmalang` sudah dibuat.
2. Jalankan:
   ```bash
   mvn spring-boot:run
   ```
3. 