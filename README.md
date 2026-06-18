ValoBase App

## 1. Deskripsi Aplikasi
ValoBase adalah aplikasi Android native yang dikembangkan menggunakan Jetpack Compose untuk menyajikan ensiklopedia taktis dari karakter agen di permainan Valorant. Aplikasi ini dibangun dengan mengimplementasikan standar arsitektur modern MVVM (Model-View-ViewModel), menggunakan StateFlow untuk manajemen state reaktif, serta terintegrasi dengan REST API publik untuk menampilkan data secara realtime.

## 2. Dokumentasi API
Aplikasi ini mengambil (*fetch*) data menggunakan *library* Retrofit2 dari layanan web publik Valorant API. Pengambilan data ditangani secara *asynchronous* dengan Coroutines.
- Base URL : `https://valorant-api.com/`
- Endpoint : `v1/agents?isPlayableCharacter=true&language=id-ID`
- Method : `GET`
- Library Parsing : `Gson Converter`
- Data yang diparsing : `displayName` (Nama Agen), `description` (Deskripsi), `role.displayName` (Peran), `displayIcon` (Ikon Grid), dan `fullPortrait` (Gambar Detail).

## 3. Screenshot hasil aplikasi
<img width="782" height="1600" alt="image" src="https://github.com/user-attachments/assets/1fa535aa-9e17-4321-aeda-b763c35a0aaa" />
<img width="782" height="1600" alt="image" src="https://github.com/user-attachments/assets/78e83e0b-8729-4748-942d-5cbe5050fd89" />

