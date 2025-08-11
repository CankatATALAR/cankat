# Cankat E-commerce Project

Bu proje, Java Spring Boot backend ve React frontend kullanan bir e-ticaret uygulaması örneğidir.

## Teknolojiler

- Java 17, Spring Boot
- React 18
- Docker, Docker Compose
- Maven, NPM

## Özellikler

- Kullanıcı kayıt/giriş/çıkış
- JWT tabanlı güvenlik

## Başlangıç

Projeyi  çalıştırmak için:

### Backend

1. Oracle DB ayarlarını `application.properties` veya ortam değişkenlerinde yapın.
2. `mvn clean install` ile projeyi derleyin.
3. `java -jar target/backend.jar` veya IDE'den çalıştırın(ex: Intellij IDEA)

### Frontend

1. `cd frontend`
2. `npm install`
3. `npm start`

## Notlar

- Backend varsayılan olarak 8080 portunda çalışır.
- Frontend varsayılan olarak 3000 portunda çalışır ve backend API URL'sini `frontend` içindeki `.env` veya ilgili konfigürasyondan kontrol edin.
- Docker ile çalıştırmak için `docker-compose.yml` dosyasını kullanabilirsiniz.