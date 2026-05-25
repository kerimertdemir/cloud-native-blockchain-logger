# Cloud-Native Blockchain Smart Contract Deployer & Off-Chain Log System

Bu proje; merkeziyetsiz blockchain mimarisi ile bulut bilişim altyapısının hibrit entegrasyonunu sağlamak, akıllı sözleşme dağıtım süreçlerini otomatikleştirmek ve işlem verilerini optimize edilmiş bir NoSQL katmanında saklamak amacıyla geliştirilmiş bağımsız bir sistem mühendisliği çalışmasıdır.

## 🚀 Proje Mimarisi ve Akışı
1. **On-Chain Mimarisi:** Java (`Web3j`) tabanlı ana uygulama, AWS EC2 Ubuntu sunucusu üzerinde barındırılan bağımsız Ethereum RPC node'una (`Ganache Core`) bağlanarak akıllı sözleşmeyi (Smart Contract) ağa deploy eder.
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
