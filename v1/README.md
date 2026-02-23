# SisBank v1.0 - legacy Banking System

Bu proje, Spring MVC ve Hibernate 3 kullanılarak geliştirilmiş, klasik bir bankacılık yönetim sistemi prototipidir. 

## 🏗️ Mimari Özellikler
- **Framework:** Spring MVC (Klasik XML tabanlı konfigürasyon)
- **Güvenlik:** Spring Security 3 (XML tabanlı rol yönetimi)
- **Veritabanı Katmanı:** Hibernate 3 (XML Mapping - `.hbm.xml`)
- **Sunucu:** Apache Tomcat uyumlu (WAR deployment)
- **Veritabanı:** MySQL

## 🚀 Fonksiyonel Özellikler
- **Müşteri Yönetimi:** Yeni müşteri kaydı, bilgilerin güncellenmesi ve aranması.
- **Hesap Yönetimi:** Müşteriye bağlı mevduat hesaplarının açılması ve bakiye takibi.
- **Para İşlemleri:** Hesaplar arası para transferi (Havale/EFT), para yatırma ve çekme işlemleri.
- **Şube Yönetimi:** Banka şubelerinin koordinasyonu ve adres bilgileri.
- **Yetkilendirme:** 
  - `ROLE_USER`: Müşteri işlemleri.
  - `ROLE_OFFICER`: Operasyonel bankacılık işlemleri.
  - `ROLE_ADMIN`: Sistem ayarları ve personel yönetimi.

## 🛠️ Kurulum Bilgileri
1. Java 8 ve Apache Tomcat 8+ gereklidir.
2. `src/jdbc.properties` içindeki MySQL bağlantı bilgilerini güncelleyin.
3. `sisbank` adında bir veritabanı oluşturun ve tabloları Hibernate'in otomatik yaratmasını sağlayın veya şemayı içe aktarın.

---
*Not: Bu proje eğitim amaçlı geliştirilmiş bir prototiptir ve modernizasyon süreci (SisBank v2.0) için temel teşkil etmektedir.*
