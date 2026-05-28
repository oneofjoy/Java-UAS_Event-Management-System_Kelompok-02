# Event Organizer Management System

Sistem ini merupakan project berbasis **Java Object-Oriented Programming (OOP)** yang dibuat untuk membantu pengelolaan event secara terstruktur. Program menyediakan fitur login berdasarkan role pengguna, manajemen event, pembelian tiket, pengajuan private event, serta verifikasi event oleh Event Organizer.

Pada implementasinya, sistem menerapkan konsep utama OOP seperti **Encapsulation, Inheritance, Polymorphism, dan Abstraction**. Selain itu, program juga memanfaatkan struktur data seperti **LinkedList, Queue, dan Stack** untuk membantu pengelolaan data secara dinamis dan efisien.

---

# ✨ Fitur Utama

* Login berdasarkan role pengguna
* Manajemen data event (CRUD)
* Pembelian tiket event
* Pembuatan private event
* Verifikasi private request
* Generate unique code ticket
* Dashboard berbeda sesuai role pengguna
* Akses guest untuk melihat public event

---

# 🛠️ Teknologi yang Digunakan

* Java
* Object-Oriented Programming (OOP)
* Java Collection Framework

  * LinkedList
  * Queue
  * Stack

---

# 👥 Pembagian Tugas Kelompok

| Nama Anggota             | Pembagian Tugas                  |
| ------------------------ | -------------------------------- |
| Emmanuel Wilson Fernando | Membuat kode beserta strukturnya |
| Humayra Anindhya Hadi    | Membuat laporan project          |
| Tamara Fayola            | Membuat laporan project          |
| Jovandro Gerard Diasz    | Membuat kode beserta strukturnya |
| Herdiansyah Aprilian     | Membuat laporan project          |

---

# 📌 Konsep OOP yang Digunakan

### Encapsulation

Digunakan pada class `Event` dan `PrivateRequest` dengan atribut private serta getter-setter untuk menjaga keamanan data.

### Inheritance

Class `EventOrganizer` dan `EventUser` mewarisi abstract class `Account`.

### Polymorphism

Method `dashboard()` diimplementasikan berbeda pada setiap role pengguna.

### Abstraction

Menggunakan abstract class `Account` sebagai dasar seluruh akun sistem.

---

# 📂 Struktur Class

* `Account`
* `EventOrganizer`
* `EventUser`
* `Guest`
* `Event`
* `Ticket`
* `PrivateRequest`
* `EventSystem`

---


# 📖 Project Description

Project ini dibuat sebagai implementasi pembelajaran struktur data dan pemrograman berorientasi objek (OOP) menggunakan Java dalam studi kasus sistem manajemen event berbasis role pengguna.
