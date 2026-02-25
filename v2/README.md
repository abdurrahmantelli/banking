# SisBank v2.0 - Modernized Banking API

SisBank v1.0 projesinin günümüz standartlarına göre yeniden yazılmış ve genişletilmiş hali.

## ✨ v1.0'dan v2.0'a Yenilikler

| Konu | v1.0 | v2.0 |
| :--- | :--- | :--- |
| Framework | Spring MVC + XML Config | Spring Boot 3.2 |
| ORM | Hibernate (hbm.xml) | Spring Data JPA (@Entity) |
| Güvenlik | Spring Security 3 (XML) | Spring Security 6 (JWT) |
| Para Birimi | `double` | `BigDecimal` |
| Cache | Yok | Redis (CDC ile otomatik senkron) |
| Mesajlaşma | Yok | Apache Kafka |
| CDC | Yok | Debezium |

---

## 🏗️ v2 Mimari Yapısı (App, DB, Cache)

Aşağıdaki şemada uygulamanın veritabanı ve cache katmanları ile nasıl etkileşime girdiği gösterilmiştir:

```
      ┌───────────────────┐
      │   Client / User   │
      └─────────┬─────────┘
                │ REST API (JWT)
                ▼
      ┌───────────────────┐
      │   Spring Boot     │
      │   Application     │
      └──────┬─────┬──────┘
             │     │
    (1) Write│     │(2) Read (Fast Path)
             ▼     ▼
      ┌────────────┐     ┌────────────┐
      │  MySQL DB  │     │   Redis    │
      │ (Primary)  │     │  (Cache)   │
      └─────┬──────┘     └─────▲──────┘
            │                  │
            │      (3) CDC     │
            └──────────────────┘
              Debezium + Kafka 
              + Python Bridge
```

1.  **Write Path:** Uygulama tüm yazma işlemlerini (Insert/Update) doğrudan MySQL veritabanına yapar.
2.  **Read Path:** Okuma işlemleri öncelikle hızlı Redis cache katmanından karşılanması hedeflenir.
3.  **CDC Sync:** MySQL'deki her değişim Debezium/Kafka zinciri üzerinden saniyeler içinde Redis'e aktarılır.

---

## 🛠️ Teknolojiler

**Backend:**
- Java 17, Spring Boot 3.2, JPA, Security (JWT), Kafka, Redis

**Altyapı (Docker):**
- MySQL 8, Kafka, Zookeeper, Debezium, Redis 7

---

## 🐳 Docker ile Altyapıyı Başlatma

Altyapı servislerini (Kafka, DB, Cache vb.) Docker üzerinden başlatabilirsiniz:

```bash
cd v2/
docker-compose up -d
```

Ardından uygulamayı başlatın:
```bash
mvn spring-boot:run
```

---
*Bu proje SisBank serisinin modernizasyon ve sistem mühendisliği aşamasıdır.*
