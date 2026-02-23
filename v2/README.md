# SisBank v2.0 - Modernized Banking API

SisBank v1.0 projesinin günümüz standartlarına (Spring Boot 3, REST API) göre yeniden yazılmış hali.

## ✨ Yenilikler (v1.0 vs v2.0)
- **Framework:** Spring Boot 3.2+ (Eski XML konfigürasyonları tamamen kaldırıldı).
- **Veritabanı:** Spring Data JPA + MySQL (Hibernate mapping artık @Entity anotasyonları ile sağlanıyor).
- **Bağlantı Hassasiyeti:** Parasal işlemler için `double` yerine `BigDecimal` kullanımı.
- **Mimari:** RESTful API yapısı (JSON tabanlı iletişim).
- **Güvenlik:** Java tabanlı Spring Security yapılandırması.
- **Hata Yönetimi:** Konsol çıktıları yerine merkezi Exception Handling ve Transactional rollback güvenliği.

## 🚀 Teknolojiler
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL / H2 (Testing)
- Lombok
- JUnit 5 & AssertJ

## 🛠️ Başlangıç
Projeyi çalıştırmak için:
1. `src/main/resources/application.properties` dosyasındaki MySQL bilgilerini ayarlayın.
2. `mvn clean install` komutuyla bağımlılıkları yükleyin.
3. `mvn spring-boot:run` ile uygulamayı başlatın.

---
*Bu proje SisBank serisinin modernizasyon aşamasıdır.*
