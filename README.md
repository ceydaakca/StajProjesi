Staj Projesi:
"Local Veritabanı Üzerinde Çalışan Ürün ve Sipariş Yönetim Web Servisi"
________________________________________
Hedef:
•	Kendi bilgisayarında veritabanını kurmayı öğrenir.
•	Web servis (REST API) mimarisini kavrar.
•	Java Spring Boot ile gerçek bir backend projesi geliştirir.
•	Basit API endpoint’leri geliştirerek JSON response üretir.
•	CRUD, veri validasyonu, hata yönetimi gibi temel konulara hakim olur.
________________________________________
Teknik Stack:
Bileşen	Teknoloji
Veritabanı	MySQL (veya PostgreSQL / SQLite)
Backend	Java Spring Boot
ORM	Spring Data JPA (Hibernate)
API Test	Postman
Proje Yapısı	Maven / Gradle
IDE	IntelliJ IDEA veya Eclipse
Opsiyonel	Docker (MySQL container için)
________________________________________
Modüller:
1.	Ürün Yönetimi
o	Ürün ekle, listele, sil, güncelle.
2.	Stok Yönetimi
o	Ürün stoklarını yönet.
3.	Sipariş Yönetimi
o	Sipariş oluştur, listele, iptal et.
4.	Kullanıcı Girişi (Opsiyonel)
o	Basic Auth veya Token bazlı login (basit seviyede).
________________________________________
Yapılacaklar:
1. Local Database Kurulumu:
•	MySQL Server'ı lokal bilgisayara kuracak. >> PostgreSQL olsun
•	product, order, stock tablolarını tasarlayacak.
•	MySQL Workbench veya DBeaver kullanmayı öğrenecek.
2. Spring Boot Proje Oluşturma:
•	Maven tabanlı Spring Boot projesi kuracak.
•	Bağımlılıklar: spring-boot-starter-web, spring-boot-starter-data-jpa, mysql-connector-java
3. Entity-Repository-Service-Controller Katmanları:
•	Entity: Product, Order, Stock Entity sınıfları.
•	Repository: Spring Data JPA ile CRUD repository'leri.
•	Service Layer: İş mantığını burada yazacak (örneğin: sipariş verirken stoktan düşme).
•	Controller: REST API endpoint'leri (/products, /orders vs).
4. API Endpoints:
•	GET /products
•	POST /products
•	PUT /products/{id}
•	DELETE /products/{id}
•	POST /orders (stok kontrolü yapacak)
•	GET /orders
5. Test:
•	Postman ile API endpoint’lerini test edecek.
•	JSON formatında response döndürmeyi görecek.
________________________________________
Ekstra +1 Seviye (İleri Seviye İçin):
•	Exception Handling (Global Error Handler)
•	DTO-Entity mapping (ModelMapper)
•	Simple JWT Authentication (Opsiyonel)
•	Docker Compose ile MySQL + Spring Boot birlikte ayağa kaldırma.
•	Swagger ile API dokümantasyonu.
________________________________________
Bu Proje Stajyere Ne Katar?
•	Local Database kurma & yönetme
•	Java Spring Boot REST API geliştirme
•	Gerçek iş akışına benzer backend süreci deneyimi
•	Katmanlı yapı ve SOLID prensiplerine giriş
•	API test & debugging becerisi

