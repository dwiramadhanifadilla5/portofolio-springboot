# Website Portofolio Pribadi – Spring Boot

## Deskripsi
Website portofolio pribadi berbasis Spring Boot yang digunakan untuk menampilkan profil mahasiswa, riwayat pendidikan, keahlian, proyek, dan informasi kontak.

Project ini juga menyediakan REST API yang dapat diuji menggunakan HTTPie.

## Teknologi yang Digunakan
- Java 21 (target project)
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Thymeleaf
- Spring Validation
- HTML dan CSS
- HTTPie

## Fitur Website
1. Menampilkan profil pribadi.
2. Menampilkan riwayat pendidikan.
3. Menampilkan daftar keahlian.
4. Menampilkan daftar proyek.
5. Menampilkan informasi kontak.
6. Formulir pesan kontak.

## Daftar Endpoint API

| Method | Endpoint | Fungsi |
|---|---|---|
| GET | `/api/profile` | Menampilkan profil |
| GET | `/api/skills` | Menampilkan keahlian |
| GET | `/api/projects` | Menampilkan semua proyek |
| GET | `/api/projects/{id}` | Menampilkan proyek berdasarkan ID |
| POST | `/api/projects` | Menambahkan proyek |
| PUT | `/api/projects/{id}` | Memperbarui proyek |
| DELETE | `/api/projects/{id}` | Menghapus proyek |
| POST | `/api/contact` | Mengirim pesan kontak |

## Cara Menjalankan Project

1. Pastikan Java dan Maven tersedia.
2. Buka folder project melalui Visual Studio Code.
3. Jalankan perintah berikut pada terminal:

```bash
./mvnw spring-boot:run
```

Untuk Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

4. Buka browser dan akses:

```text
http://localhost:8080
```

## Identitas Pengembang

- Nama: Fadilla Dwi Ramadhani
- NIM: 202515023
- Program Studi: Teknologi Rekayasa Perangkat Lunak
- GitHub: [dwiramadhanifadilla5](https://github.com/dwiramadhanifadilla5)

---
Dibuat sebagai tugas pengembangan website portofolio pribadi menggunakan Spring Boot.
