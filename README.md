# Cloud-Native Blockchain Smart Contract Deployer & Off-Chain Log System

Bu proje, Ankara Üniversitesi Bilgisayar Mühendisliği Bölümü BLM3522 - Bulut Bilişim ve Uygulamaları dersi kapsamında geliştirilmiş; merkeziyetsiz blockchain mimarisi ile bulut bilişim altyapısının hibrit entegrasyonunu sağlayan Java tabanlı bir sistem mühendisliği çalışmasıdır.

## 🚀 Proje Mimarisi ve Akışı
1. **On-Chain Mimarisi:** Java (`Web3j`) uygulaması, AWS EC2 Ubuntu sunucusu üzerinde barındırılan Ethereum RPC node'una (`Ganache Core`) bağlanarak akıllı sözleşmeyi (Smart Contract) ağa deploy eder.
2. **Off-Chain Mimarisi:** Dağıtım işlemi sonrasında üretilen benzersiz kontrat adresi, cüzdan bilgisi ve zaman damgası, yüksek performanslı sorgulama mimarisi ve veri tutarlılığı gereğince bulut tabanlı NoSQL veritabanına (`AWS DynamoDB`) gerçek zamanlı olarak loglanmaktadır.

## 🛠️ Kullanılan Teknolojiler
* **Backend Framework:** Java & Maven
* **Blockchain Entegrasyonu:** Web3j Core
* **Blockchain Node:** Ganache Core (AWS EC2 Ubuntu Server - Stockholm Bölgesi)
* **Bulut NoSQL Veritabanı:** AWS DynamoDB (eu-north-1)
* **Kimlik Doğrulama Altyapısı:** AWS CLI v2

## 📦 Kurulum ve Yerel Çalıştırma

### 1. Ön Gereksinimler
Projenin yerel bilgisayarınızda AWS kaynaklarına güvenli bir şekilde erişebilmesi için AWS CLI aracının kurulu ve yetkilendirilmiş olması gerekmektedir:
```bash
aws configure
# Sırasıyla AWS Access Key ID, Secret Key, eu-north-1 ve json ayarlarını giriniz.
