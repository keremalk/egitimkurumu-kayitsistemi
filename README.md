# Eğitim Kurumu Kayıt ve Yönetim Sistemi (Java Swing & MySQL)

**Java Swing**, **JDBC** ve **MySQL** kullanılarak geliştirilmiş masaüstü eğitim kurumu kayıt ve yönetim uygulamasıdır. Yönetici kimlik doğrulaması sonrası kursiyer kayıtları üzerinde CRUD (ekleme, listeleme, güncelleme, silme) ve arama/filtreleme işlemleri sunar. *(Akademik Temel ders/örnek uygulama altyapısı üzerine düzenlenip geliştirilmiştir.)*

Veritabani: XAMPP / MySQL (Port: 3306)
Ornek admin girisi (yerel test): admin / admin123

## Kullanılan Teknolojiler ve Kütüphaneler

- **Programlama Dili:** Java (JDK ile uyumlu masaüstü uygulaması)
- **Arayüz Kütüphanesi:** Java Swing (`JFrame`, `JPanel`, `JTable`, `JPasswordField`, buton/alan bileşenleri ve varsa NetBeans `.form` tasarımları)
- **Veritabanı Erişimi:** JDBC (`java.sql.Connection`, `PreparedStatement`, `ResultSet`, `DriverManager`)
- **Veritabanı Sunucusu:** MySQL (`dershane` veritabanı; `adminler` ve `kayitlar` tabloları)
- **JDBC Sürücüsü:** MySQL Connector/J (`mysql-connector-j-8.2.0.jar)
- **Geliştirme Ortamı:** Apache NetBeans IDE

## Özellikler

- **Yönetici Giriş Ekranı (`girisEkrani` & `girisislemleri`):** Kullanıcı adı ve şifre doğrulaması ile yetkili erişim.
- **Şifre Göster / Gizle:** Giriş formunda şifre alanının maskelenmesini açıp kapatabilme.
- **Yönetim Paneli (`islemlerEkrani`):** Giriş sonrasında merkezi bağlantı nesnesi (`con`) üzerinden veritabanı işlemlerine geçiş.
- **Kursiyer Ekleme (Create):** Yeni kursiyer kaydını `kayitlar` tablosuna ekleme.
- **Listeleme ve Toplam Kayıt Sayacı (Read):** Kayıtları `JTable` üzerinde görüntüleme ve toplam kayıt sayısını takip etme.
- **Güncelleme (Update):** Seçili kursiyer kaydının bilgilerini düzenleyip veritabanına yansıtma.
- **Silme (Delete):** Seçili kursiyer kaydını veritabanından kaldırma.
- **Arama / Filtreleme:** Kayıtlar içinde kriterlere göre arama yaparak tabloyu daraltma.

## Proje Yapısı

```text
egitimkurumu-kayitsistemi/
├── src/
│   ├── databaseBilgileri.java   # Bağlantı sabitleri (host, port, veritabanı, kullanıcı, şifre)
│   ├── girisEkrani.java          # Yönetici giriş arayüzü ve şifre göster/gizle
│   ├── girisislemleri.java       # Kimlik doğrulama mantığı
│   └── islemlerEkrani.java       # CRUD, arama ve JTable yönetim ekranı
├── dershane.sql                  # dershane veritabanı ve tablo şeması
├── screenshots/giris.png, arayuz.png                  # Giriş ve yönetim ekranı görselleri
└── README.md
