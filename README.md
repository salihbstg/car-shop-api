# Car Shop API - Mikroservis Mimarisi

## 1. Proje Tanıtımı

Car Shop API, araç satışı ve müşteri yönetimi için geliştirilmiş modern bir mikroservis mimarisidir. Proje, Spring Boot tabanlı birden fazla bağımsız servisten oluşmakta ve API Gateway üzerinden tek bir giriş noktası sunmaktadır.

Projenin temel amacı, kullanıcıların araçları satın almasını, müşteri bilgilerini yönetmesini ve medya dosyalarını yüklemesini sağlayan güvenli ve ölçeklenebilir bir sistem oluşturmak.

## 2. Kullanılan Teknolojiler

### Backend Framework
- **Spring Boot 3.x** - Microservis mimarisi için temel framework
- **Spring Security** - Kimlik doğrulama ve yetkilendirme
- **Spring Cloud Gateway** - API Gateway yönetimi

### Veritabanı
- **PostgreSQL** - İlişkisel veritabanı
- **Hibernate/JPA** - ORM framework

### Güvenlik
- **JWT (JSON Web Token)** - Token tabanlı kimlik doğrulama
- **BCrypt** - Şifre hashleme

### API Dokümantasyonu
- **SpringDoc OpenAPI** - Swagger UI entegrasyonu

### Medya Yönetimi
- **Cloudinary** - Medya dosyası depolama ve yönetimi

### Build & Deployment
- **Maven** - Build otomasyonu
- **Feign Client** - Servisler arası iletişim

## 3. Mikroservis Mimarisi ve Servislerin Görevleri

Proje 5 ana mikroservisten oluşmaktadır:

### 3.1. API Gateway (Port: 8080)
- Tüm isteklerin giriş noktası
- Route yönlendirme
- Swagger UI birleştirme
- CORS yapılandırması

### 3.2. Auth Service (Port: 8088)
- Kullanıcı kayıt ve giriş işlemleri
- JWT token oluşturma ve doğrulama
- Şifre hashleme ve doğrulama
- Kullanıcı bilgilerini yönetme

### 3.3. Car Service (Port: 8082)
- Araç ekleme, güncelleme, silme ve listeleme
- Araç plakası doğrulama
- Araç resim yönetimi
- Müşteri bilgilerini çekme (Feign Client)

### 3.4. Customer Service (Port: 8081)
- Müşteri kayıt ve yönetimi
- Müşteri bilgilerini güncelleme
- Müşteri sorgulama (email, telefon, kullanıcı adı)
- Müşteri silme işlemleri

### 3.5. Media Service (Port: 8083)
- Medya dosyası yükleme
- Cloudinary entegrasyonu
- Resim URL yönetimi

## 4. Servisler Arası İletişim

Servisler arası iletişim için **Feign Client** kullanılmaktadır:

- **Auth Service** → **Customer Service**: Müşteri bilgilerini sorgulama
- **Car Service** → **Customer Service**: Araç sahibinin müşteri bilgilerini çekme
- **Car Service** → **Media Service**: Araç resimlerini yükleme

## 5. API Endpoint'leri

### 5.1. API Gateway Endpoints

| Metod | Endpoint | Açıklama |
|-------|----------|-----------|
| GET | /swagger-ui/index.html | Swagger UI |
| GET | /v3/api-docs | OpenAPI spec |

### 5.2. Auth Service Endpoints (`/auth`)

| Metod | Endpoint | Açıklama | İstek Gövdesi | Cevap Gövdesi |
|-------|----------|----------|---------------|---------------|
| POST | /register | Kullanıcı kayıt | RegisterRequest | RegisterResponse |
| POST | /login | Kullanıcı giriş | LoginRequest | LoginResponse |
| POST | /refresh | Token yenileme | RefreshTokenRequest | LoginResponse |

**RegisterRequest:**
```json
{
  "email": "user@example.com",
  "username": "user123",
  "password": "securePassword123",
  "phone": "+905551234567"
}
```

**LoginRequest:**
```json
{
  "email": "user@example.com",
  "password": "securePassword123"
}
```

**RefreshTokenRequest:**
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### 5.3. Customer Service Endpoints (`/api/v1/customers`)

| Metod | Endpoint | Açıklama | İstek Gövdesi | Cevap Gövdesi |
|-------|----------|----------|---------------|---------------|
| POST | / | Müşteri ekle | CreateCustomerRequest | CustomerResponse |
| GET | /{id} | Müşteri getir | - | CustomerResponse |
| PUT | /{id} | Müşteri güncelle | CustomerUpdateRequest | CustomerResponse |
| DELETE | /{id} | Müşteri sil | - | void |
| GET | /by-phone?phone=... | Telefonla sorgula | - | Boolean |
| GET | /by-email?email=... | Email ile sorgula | - | CustomerResponse |
| GET | /by-username?username=... | Kullanıcı adı ile sorgula | - | CustomerResponse |
| GET | /page | Müşteri listesi (paginated) | - | Page<CustomerResponse> |

**CreateCustomerRequest:**
```json
{
  "email": "customer@example.com",
  "username": "customer123",
  "password": "securePassword123",
  "phone": "+905551234567"
}
```

**CustomerUpdateRequest:**
```json
{
  "email": "customer@example.com",
  "username": "customer123",
  "phone": "+905551234567"
}
```

**CustomerResponse:**
```json
{
  "id": 1,
  "email": "customer@example.com",
  "username": "customer123",
  "phone": "+905551234567",
  "createdAt": "2024-01-01T00:00:00Z"
}
```

### 5.4. Car Service Endpoints (`/api/v1/cars`)

| Metod | Endpoint | Açıklama | İstek Gövdesi | Cevap Gövdesi |
|-------|----------|----------|---------------|---------------|
| POST | / | Araç ekle | CreateCarRequest | CarResponse |
| GET | /{id} | Araç getir | - | CarResponse |
| PUT | /{id} | Araç güncelle | UpdateCarRequest | CarResponse |
| DELETE | /{id} | Araç sil | - | void |
| GET | /page | Araç listesi (paginated) | - | Page<CarResponse> |
| GET | /by-brand?brand=... | Markaya göre filtrele | - | Page<CarResponse> |
| GET | /by-fuel-type?fuelType=... | Yakıt tipine göre filtrele | - | Page<CarResponse> |
| GET | /by-customer/{customerId} | Müşteriye ait araçlar | - | List<CarResponse> |

**CreateCarRequest:**
```json
{
  "brand": "Toyota",
  "model": "Corolla",
  "year": 2024,
  "fuelType": "BENZIN",
  "plate": "34 ABC 123",
  "customerId": 1,
  "imageUrls": [
    "https://res.cloudinary.com/...",
    "https://res.cloudinary.com/..."
  ]
}
```

**UpdateCarRequest:**
```json
{
  "brand": "Toyota",
  "model": "Corolla",
  "year": 2024,
  "fuelType": "BENZIN",
  "plate": "34 ABC 123",
  "imageUrls": [
    "https://res.cloudinary.com/..."
  ]
}
```

**CarResponse:**
```json
{
  "id": 1,
  "brand": "Toyota",
  "model": "Corolla",
  "year": 2024,
  "fuelType": "BENZIN",
  "plate": "34 ABC 123",
  "customerId": 1,
  "imageUrls": [
    "https://res.cloudinary.com/..."
  ],
  "createdAt": "2024-01-01T00:00:00Z"
}
```

### 5.5. Media Service Endpoints (`/api/media`)

| Metod | Endpoint | Açıklama | İstek Gövdesi | Cevap Gövdesi |
|-------|----------|----------|---------------|---------------|
| POST | /upload | Medya yükle | MultipartFile | String (URL) |

**Upload Request:**
```
Content-Type: multipart/form-data
file: [image.jpg]
```

**Upload Response:**
```
https://res.cloudinary.com/your-cloud-name/upload/v1704067200/image.jpg
```

## 6. Ortam Değişkenleri

### API Gateway
```bash
# application.properties
# Ortam değişkenleri gerektirmez
```

### Auth Service
```bash
# .env dosyası
DB_URL=jdbc:postgresql://localhost:5432/auth_db
DB_USERNAME=auth_user
DB_PASSWORD=auth_password
SECRET_KEY=your-32-character-secret-key-here
```

### Customer Service
```bash
# .env dosyası
DB_URL=jdbc:postgresql://localhost:5432/customer_db
DB_USERNAME=customer_user
DB_PASSWORD=customer_password
SECRET_KEY=your-32-character-secret-key-here
```

### Car Service
```bash
# .env dosyası
DB_URL=jdbc:postgresql://localhost:5432/car_db
DB_USERNAME=car_user
DB_PASSWORD=car_password
SECRET_KEY=your-32-character-secret-key-here
```

### Media Service
```bash
# .env dosyası
CLOUD_NAME=your-cloudinary-cloud-name
API_KEY=your-cloudinary-api-key
API_SECRET=your-cloudinary-api-secret
```

## 7. Kurulum ve Çalıştırma

### 7.1. Veritabanı Kurulumu

PostgreSQL veritabanını kurun ve gerekli veritabanlarını oluşturun:

```bash
# PostgreSQL'e bağlan
psql -U postgres

# Veritabanları oluştur
CREATE DATABASE auth_db;
CREATE DATABASE customer_db;
CREATE DATABASE car_db;
CREATE DATABASE media_db;
```

### 7.2. Ortam Değişkenlerini Ayarlama

Her servis için `.env` dosyası oluşturun:

```bash
# Auth Service
cd auth-service
cp src/main/resources/application.properties.template src/main/resources/application.properties
# .env dosyası oluştur
echo "DB_URL=jdbc:postgresql://localhost:5432/auth_db" > .env
echo "DB_USERNAME=auth_user" >> .env
echo "DB_PASSWORD=auth_password" >> .env
echo "SECRET_KEY=your-32-character-secret-key-here" >> .env
```

### 7.3. Servisleri Başlatma

```bash
# 1. Media Service (Port: 8083)
cd media-service
mvn spring-boot:run

# 2. Customer Service (Port: 8081)
cd ../customer-service
mvn spring-boot:run

# 3. Car Service (Port: 8082)
cd ../car-service
mvn spring-boot:run

# 4. Auth Service (Port: 8088)
cd ../auth-service
mvn spring-boot:run

# 5. API Gateway (Port: 8080)
cd ../api-gateway
mvn spring-boot:run
```

### 7.4. Tüm Servisleri Tek Komutla Başlatma

```bash
# Her servis için ayrı terminal açın veya background'da çalıştırın
# Örneğin:
cd media-service && mvn spring-boot:run &
cd ../customer-service && mvn spring-boot:run &
cd ../car-service && mvn spring-boot:run &
cd ../auth-service && mvn spring-boot:run &
cd ../api-gateway && mvn spring-boot:run &
```

### 7.5. Docker ile Çalıştırma (Opsiyonel)

```bash
# Docker Compose kullanarak tüm servisleri başlatın
docker-compose up -d
```

## 8. Test

### 8.1. Unit Testleri Çalıştırma

```bash
# Her servis için
cd auth-service
mvn test

cd customer-service
mvn test

cd car-service
mvn test

cd media-service
mvn test
```

### 8.2. Integration Testleri Çalıştırma

```bash
# Tüm projede
mvn verify
```

## 9. Swagger UI

Swagger UI'yi görüntülemek için tarayıcınızda şu adresi açın:

```
http://localhost:8080/swagger-ui/index.html
```

## 10. Hata Kodları

### 400 Bad Request
- Geçersiz istek gövdesi
- Eksik zorunlu alanlar

### 401 Unauthorized
- Geçersiz veya eksik token

### 403 Forbidden
- Yetki hatası

### 404 Not Found
- İstenen kaynak bulunamadı

### 409 Conflict
- Kaynak zaten var (örn: aynı email, aynı plaka)

### 500 Internal Server Error
- Sunucu hatası

## 11. Güvenlik Notları

1. Tüm endpoint'ler JWT token ile korunmalıdır
2. Token'ı header'da `Authorization: Bearer <token>` formatında gönderin
3. Şifreler BCrypt ile hashlenmiştir
4. Token süresi 1 saat, refresh token süresi 7 gündür
5. Production'da SECRET_KEY'i güvenli bir şekilde saklayın

## 12. Lisans

Bu proje eğitim amaçlıdır.

