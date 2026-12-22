-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Anamakine: 127.0.0.1
-- Üretim Zamanı: 17 Ara 2026, 10:47:40
-- Sunucu sürümü: 10.4.32-MariaDB
-- PHP Sürümü: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;



CREATE TABLE `adminler` (
  `id` int(11) NOT NULL,
  `kullaniciAdi` text NOT NULL,
  `sifre` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_turkish_ci;


INSERT INTO `adminler` (`id`, `kullaniciAdi`, `sifre`) VALUES
(1, 'admin', '0101');


CREATE TABLE `kayitlar` (
  `id` int(11) NOT NULL,
  `tckimlik` text NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `dogumyeri` text NOT NULL,
  `dogumtarihi` text NOT NULL,
  `basvurulankurs` text NOT NULL,
  `basvurutarihi` text NOT NULL,
  `ceptelefonu` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_turkish_ci;

INSERT INTO `kayitlar` (`id`, `tckimlik`, `ad`, `soyad`, `dogumyeri`, `dogumtarihi`, `basvurulankurs`, `basvurutarihi`, `ceptelefonu`) VALUES
(1, '1111111', 'Ali', 'Taştan', 'Balıkesir', '07.11.1999', 'Bilgisayar', '11.01.2027', '0533434344');

ALTER TABLE `adminler`
  ADD PRIMARY KEY (`id`);

ALTER TABLE `kayitlar`
  ADD PRIMARY KEY (`id`);

ALTER TABLE `adminler`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;


ALTER TABLE `kayitlar`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;