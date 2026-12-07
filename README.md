# Car Shop API - Mikroservis Projesi

## Proje Tanıtımı

Bu proje, bir araba satış platformu için geliştirilmiş tam kapsamlı bir mikroservis mimarisidir. Proje, kullanıcı yönetimi, araç yönetimi, müşteri yönetimi ve medya yükleme gibi temel işlevleri sunan 5 ana servisten oluşmaktadır. Proje, Spring Boot framework'ü kullanılarak geliştirilmiş ve JWT tabanlı kimlik doğrulama sistemi ile korunmaktadır.

Projenin temel amacı, kullanıcıların araçları satın alabilmeleri, yönetebilmeleri ve platformda güvenli bir şekilde işlem yapabilmeleri için modern bir API altyapısı sunmaktır.

## Mimari ve Mikroservis Yapısı

Proje, aşağıdaki 5 ana mikroservisten oluşmaktadır. Her servis bağımsız olarak geliştirilmiş ve API Gateway üzerinden erişilebilir durumda.

### 1. Auth Service (Kimlik Doğrulama Servisi)
- **Port:** 8088
- **Görev:** Kullanıcı kayıt, giriş ve token yönetimi
- **Endpoint'ler:**
  - `POST /auth/register` - Kullanıcı kaydı
  - `POST /auth/login` - Kullanıcı girişi
  - `POST /auth/refresh` - Token yenileme
- **Teknolojiler:** JWT, Spring Security

### 2. Car Service (Araç Yönetimi Servisi)
- **Port:** 8082
- **Görev:** Araç CRUD işlemleri, marka/fiyat filtreleme
- **Endpoint'ler:**
  - `POST /api/v1/cars` - Araç ekleme
  - `GET /api/v1/cars` - Tüm araçları listeleme
  - `GET /api/v1/cars/{id}` - Araç detayı
  - `GET /api/v1/cars/by-customer-id` - Müşteriye ait araçlar
  - `PATCH /api/v1/cars/{id}` - Araç güncelleme
  - `DELETE /api/v1/cars/{id}` - Araç silme
- **Teknolojiler:** Spring Data JPA, Spring Security, JWT

### 3. Customer Service (Müşteri Yönetimi Servisi)
- **Port:** 8081
- **Görev:** Müşteri kayıt, sorgulama ve yönetimi
- **Endpoint'ler:**
  - `POST /api/v1/customers` - Müşteri ekleme
  - `GET /api/v1/customers` - Tüm müşterileri listeleme
  - `GET /api/v1/customers/{id}` - Müşteri detayı
  - `GET /api/v1/customers/by-email` - Email ile müşteri sorgulama
  - `GET /api/v1/customers/by-phone` - Telefon ile varlık kontrolü
  - `PATCH /api/v1/customers/{id}` - Müşteri güncelleme
  - `DELETE /api/v1/customers/{id}` - Müşteri silme
  - `GET /api/v1/customers/me` - Token ile müşteri bilgisi
- **Teknolojiler:** Spring Data JPA, Spring Security, JWT

### 4. Media Service (Medya Yükleme Servisi)
- **Port:** 8083
- **Görev:** Araç fotoğraflarının buluta yükleme
- **Endpoint'ler:**
  - `POST /api/media/upload` - Dosya yükleme
- **Teknolojiler:** Cloudinary, Spring MVC

### 5. API Gateway
- **Port:** 8080
- **Görev:** Tüm servislerin merkezi giriş noktası, route yönlendirme
- **Teknolojiler:** Spring Cloud Gateway

## Servisler Arası İletişim

Servisler arası iletişim **Feign Client** kullanılarak sağlanmaktadır:

### Auth Service → Customer Service
