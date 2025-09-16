Dinathan Fahrezi 2409116050
Struktur Program


<img width="308" height="181" alt="image" src="https://github.com/user-attachments/assets/d15ff6f6-be99-41b9-96a5-bee5a5c7ceed" />


1. Package main
   berisi class Main.java yang menjadi entry point program untuk menampilkan menu, menerima input pengguna, dan memanggil method pada PembangunanService guna menjalankan operasi CRUD serta pencarian data.

2. package model
   Berisi class Pembangunan.java yang merepresentasikan struktur data dari sebuah catatan pembangunan atau perbaikan kota.

3. package service
   Package service berisi class PembangunanService.java yang menangani seluruh logika bisnis program, seperti menambah data dengan membuat objek Pembangunan baru dan menyimpannya dalam daftar, menampilkan semua catatan yang tersimpan, memperbarui data proyek tertentu sesuai pilihan pengguna, menghapus catatan dari daftar, mencari catatan berdasarkan kata kunci nama proyek, serta melakukan validasi input agar tidak ada data kosong atau salah format.
   
**Deskripsi Program**


Program ini merupakan sebuah sistem CRUD (Create, Read, Update, Delete) yang berfungsi untuk mencatat berbagai informasi tentang pembangunan

**Alur Program**
 

*Menu Awal
  
   
   <img width="426" height="175" alt="image" src="https://github.com/user-attachments/assets/2f385232-e92e-4e83-82d5-443fbdfe04d6" />


Tampilan awal ketika pertama kali menjalankan program

1. Tambahkan Catatan


    <img width="654" height="440" alt="image" src="https://github.com/user-attachments/assets/bc3b2ef4-c02e-472b-914c-7387b4a98e82" />


   Pilihan ini berfungsi untuk menambahkan catatan informasi
   
2. Lihat Catatan


    <img width="430" height="445" alt="image" src="https://github.com/user-attachments/assets/94477212-09a0-46c8-bcd1-a2f43d5410bb" />



   pilihan ini berfungsi untuk melihat catatan informasi yang sudah kita tambahkan tadi
   
3. Ubah Catatan


    <<img width="657" height="446" alt="image" src="https://github.com/user-attachments/assets/ecaf5ed3-722d-49d7-bb92-91ed6fd51462" />


   pilihan ini berfungsi untuk meng update informasi yang telah tercatat
   
4. Hapus Catatan


<img width="473" height="287" alt="image" src="https://github.com/user-attachments/assets/c57d70b3-6fa0-44e8-985d-e145d53f7f1e" />

   

5. Cari catatan


   <img width="476" height="378" alt="image" src="https://github.com/user-attachments/assets/e7065036-6057-429c-b543-e5e0faf3dd95" />

6. Keluar


   <img width="810" height="313" alt="image" src="https://github.com/user-attachments/assets/52d1a5a2-6aa0-45fc-b04e-db12169cb0e1" />



**Penjelasan kode**


import java.util.ArrayList;
import java.util.Scanner;

Program menggunakan ArrayList untuk menyimpan data proyek dan Scanner untuk membaca input dari pengguna.
Class Pembangunan
Class ini merepresentasikan data proyek pembangunan/perbaikan.
Atribut yang disimpan adalah jenis, alamat, tanggal, lamaKontrak, namaProyek, dan status.
Constructor digunakan untuk mengisi data, sedangkan toString() digunakan untuk menampilkan data dalam format rapi.

Deklarasi Variabel Utama

daftarPembangunan → menyimpan semua data proyek dalam ArrayList.

scanner → membaca input dari pengguna.

pilihan → menyimpan angka menu yang dipilih pengguna.

Menu Utama dengan Perulangan
Program menampilkan menu utama menggunakan perulangan do...while.
Program akan terus berjalan sampai pengguna memilih opsi 5 (Keluar).

Menu 1 – Tambah Catatan
Pengguna diminta mengisi data proyek baru (jenis, alamat, tanggal, lama kontrak, nama proyek, status).
Data kemudian dimasukkan ke dalam ArrayList sebagai objek Pembangunan.

Menu 2 – Lihat Catatan
Jika data kosong, program menampilkan pesan bahwa belum ada catatan.
Jika ada data, program menampilkan semua catatan dengan format rapi menggunakan toString().

Menu 3 – Ubah Catatan
Program menampilkan daftar proyek dengan nomor urut.
Pengguna memilih data yang ingin diubah berdasarkan nomor.
Jika nomor valid, pengguna dapat mengganti data lama dengan data baru.

Menu 4 – Hapus Catatan
Program menampilkan daftar proyek dengan nomor urut.
Pengguna memilih data yang ingin dihapus.
Data dihapus dari ArrayList menggunakan remove().

Menu 5 - Cari Catatan
berfungsi untuk mencari data proyek yang sudah disimpan berdasarkan kata kunci pada nama proyek.

Menu 6 – Keluar
Program berhenti berjalan dan menampilkan pesan terima kasih.

