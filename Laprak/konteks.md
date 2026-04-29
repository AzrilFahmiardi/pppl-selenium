[cite_start]BAB VI SKENARIO PENGUJIAN DAN PELAPORAN BUG [cite: 1]

[cite_start]5.3 Tujuan Pembelajaran [cite: 2]
c. [cite_start]Mahasiswa mampu memahami definisi, fungsi, dan cara pembuatan skenario pengujian serta pelaporan bug [cite: 3]
d. [cite_start]Mahasiswa mampu membuat skenario pengujian serta pelaporan bug [cite: 4]

[cite_start]5.4 Dasar Teori [cite: 4]
[cite_start]Mock dan stub merupakan bagian dari kategori fake object, yaitu objek tiruan yang digunakan dalam pengujian untuk menggantikan komponen asli. [cite: 5] [cite_start]Stub adalah kelas tiruan yang telah diprogram sebelumnya untuk mengembalikan nilai tertentu sesuai kebutuhan pengujian. [cite: 6] [cite_start]Stub disuntikkan (di-inject) ke dalam kelas yang sedang diuji agar pengembang memiliki kendali penuh terhadap data masukan yang diterima sistem. [cite: 7] [cite_start]Dengan demikian, berbagai kondisi dapat direkonstruksi secara terkontrol, misalnya mensimulasikan tingkat radiasi tertentu melalui sensor tiruan. [cite: 8]

[cite_start]Sementara itu, mock adalah kelas tiruan yang tidak hanya dapat memberikan respons seperti stub, tetapi juga dapat diperiksa setelah proses pengujian selesai untuk mengetahui bagaimana interaksinya dengan kelas yang diuji. [cite: 9] [cite_start]Misalnya, kita dapat mengecek apakah suatu metode dipanggil, berapa kali dipanggil, atau dengan parameter apa metode tersebut dijalankan. [cite: 10] [cite_start]Dalam praktiknya, karena mock juga dapat diprogram untuk mengembalikan nilai tertentu seperti stub, maka mock dapat dianggap sebagai bentuk yang lebih lengkap (superset) dari stub. [cite: 11] [cite_start]Perbedaannya, stub hanya berfungsi menyediakan nilai balik, sedangkan mock memungkinkan verifikasi interaksi. [cite: 12]

[cite_start]5.5 [cite: 13]

[cite_start]I. SKENARIO PENGUJIAN [cite: 14]
[cite_start]Kasus uji adalah seperangkat data input, pra-kondisi, dan pasca kondisi eksekusi yang dikembangkan untuk melakukan verifikasi terhadap kesesuaian program dengan spesifikasi kebutuhan tertentu. [cite: 15] [cite_start]Secara umum terdapat beberapa informasi yang diperlukan dari tiap kasus uji, antara lain: [cite: 16]

1. [cite_start]Fitur: Informasi mengenai fitur atau fungsionalitas yang akan diuji. [cite: 17] [cite_start]Use case ID juga dapat digunakan sehingga lebih mudah dalam melakukan tracing. [cite: 18]
2. [cite_start]Test Case ID: Kode kasus pengujian [cite: 19]
3. [cite_start]Deskripsi: Informasi yang menjelaskan scenario yang akan diuji [cite: 20]
4. [cite_start]Tipe: Kasus uji dibagi menjadi 2 tipe: positif dan negatif. [cite: 21]
   a. [cite_start]Skenario positif adalah skenario yang dibuat untuk menguji perilaku sistem ketika kondisi normal. [cite: 22]
   b. [cite_start]Skenario negative adalah scenario yang dibuat untuk menguji perilaku sistem ketika kondisi tidak normal atau terdapat kesalahan. [cite: 23] Pada kasus fitur pendaftaran. [cite_start]Contoh kasus uji yang termasuk skenario positif adalah memasukkan data pendaftaran dengan benar sesui aturan dan lengkap. [cite: 24] [cite_start]Contoh skenario negatif adalah alamat email tidak valid, password tidak sesuai ketentuan, atau data tidak lengkap. [cite: 25]
5. Pre-Condition: Kondisi prasyarat sebelum pengujian pada kasus uji tersebut dilakukan. [cite_start]Contoh: User sudah berada pada halaman utama. [cite: 26]
6. [cite_start]Langkah Pengujian/Test Step: langkah-langkah yang dilakukan saat pengujian [cite: 27]
7. [cite_start]Data Pengujian/Test Data: Informasi ini diperlukan apabila dalam pengujian terdapat data yang harus dimasukkan dalam sistem. [cite: 28] [cite_start]Contoh pada kasus pendaftaran adalah data nama, email, dan password. [cite: 29]
8. [cite_start]Expected Result: Hasil diharapkan dari fitur yang sedang diuji. [cite: 30]
9. [cite_start]Actual Result: Hasil sebenarnya yang terjadi ketika pengujian dilakukan [cite: 31]
10. Test Status: Informasi status dari hasil pengujian. [cite_start]Beberapa status pengujian yang mungkin terjadi: [cite: 32]
    a. [cite_start]Pass: Fitur yang diuji berjalan dengan semestinya atau lolos pengujian [cite: 33]
    b. Fail: Fitur yang diuji tidak berjalan dengan semestinya atau terdapat bug [cite: 34]
    C. Blocked: Skenario tidak dapat diuji karena terdampak bug yang muncul pada fitur lain. [cite: 34, 35]

Format penulisan kasus uji dapat berbeda-beda tergantung dari kebutuhan perusahaan. [cite_start]Umumnya scenario pengujian dituliskan dalam bentuk tabular. [cite: 36] Pembuatan kasus uji dapat memanfaatkan tools sederhana seperti excel. [cite_start]Selain itu terdapat pula test case management tools berbayar seperti QASE. [cite: 37] [cite_start]Berikut adalah contoh scenario pengujian untuk kasus uji pendaftaran: [cite: 38]

[cite_start]Tabel 1. Contoh Test Case [cite: 40]

| Fitur | ID | Description | Tipe | Pre-Condition | Test Step | Test Data | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|---|---|---|---|
| UC-01 | TC-01 | User melakukan pendaftaran dengan data yang sesuai dan lengkap | Positif | User sudah masuk ke halaman registrasi | 1. User memasukkan data nama, email, dan password yang benar 2. User memilih tombol "register" | Nama: Divi Putri Email: divi.putri @gmail.com Password: KataKunci 123! | 1. Sistem menampilkan konfirmasi pendaftaran berhasil dilakukan 2. User diarahkan ke halaman beranda | V | Pass |
| UC-01 | TC-02 | User melakukan pendaftaran dengan data password yang tidak sesuai ketentuan | Negatif | User sudah masuk ke halaman registrasi | 1. User memasukkan data nama, email yang benar. 2. User memasukkan data password yang tidak sesuai ketentuan 3. User memilih tombol "register" | Nama: Divi Putri Email: divi.putri @gmail.com Password: KataKunci 123 | 1. Sistem menampilkan pesan error dan memberikan penanda pada kolom password 2. User gagal mendaftar | X | Fail |
[cite_start][cite: 39, 41]

II. [cite_start]PELAPORAN BUG [cite: 42]
[cite_start]Bug adalah kesalahan pada program yang menyebabkan program tidak berperilaku atau tidak menghasilkan keluarkan yang semestinya. [cite: 43] Semua bug yang telah dideteksi harus dilaporkan dan ditindaklanjuti. [cite_start]Pelaporan Bug / Bug Report perlu dilakukan secara benar sehingga kemungkinan bug tersebut diperbaiki menjadi semakin tinggi. [cite: 44] [cite_start]Apabila bug tidak dilaporkan dengan benar, ada kemungkinan developer tidak bisa memperbaiki karena bug tersebut irreproducible atau tidak bisa ditemukan kembali. [cite: 45] [cite_start]Beberapa informasi yang harus ditemukan dalam bug report antara lain. [cite: 46]

1. [cite_start]Title [cite: 47]
   Judul dari bug yang muncul. [cite_start]Judul harus jelas sehingga developer dapat segera memahami kesalahan yang terjadi. [cite: 48]
2. [cite_start]Description [cite: 49]
   [cite_start]Penjelasan yang lebih rinci dari bug yang terjadi [cite: 50]
3. [cite_start]Platform [cite: 51]
   [cite_start]Menjelaskan lingkungan pengujian termasuk versi software, OS, Browser, dst yang digunakan ketika melakukan pengujian. [cite: 52]
4. [cite_start]Step to reproduce [cite: 53]
   [cite_start]Langkah-langkah dalam bentuk numbered list yang menjelaskan langkah yang diperlukan untuk menghasilkan bug. [cite: 54] [cite_start]Langkah-langkah ini diperlukan untuk mempermudah developer dalam memproduksi ulang bug [cite: 55]
5. [cite_start]Expectation [cite: 56]
   [cite_start]Ekspektasi sesuai dengan test case [cite: 57]
6. [cite_start]Priority & Severity [cite: 58]
   Bug dapat diklasifikasikan menurut priority dan severity-nya. [cite_start]Priority_menunjukkan dampak kerugian bisnis yang dapat ditimbulkan (High, Medium, Low). [cite: 59] [cite_start]Severity menunjukkan dampak kerusakan yang ditimbulkan pada keseluruhan sistem (Critical, Major, Minor, Low). [cite: 60]
7. [cite_start]Attachment [cite: 61]
   [cite_start]Bukti terjadinya bug bisa berapa foto, screenshot, atau video. [cite: 62]

[cite_start]5.6 Latihan [cite: 63]
[cite_start]5.3.1 Membuat kasus uji berdasarkan user story dan acceptance criteria [cite: 64]
[cite_start]User story: Sebagai pembeli, saya ingin menambahkan produk kedalam keranjang saya sehingga saya dapat dengan mudah melihat barang-barang yang ingin saya beli dan melanjutkan proses checkout [cite: 65]
[cite_start]Acceptance criteria: [cite: 66]

1. [cite_start]Halaman daftar produk harus memiliki tombol tambah ke keranjang di setiap produknya [cite: 67]
2. [cite_start]Jumlah produk dalam keranjang belanja harus dapat dilihat melalui icon keranjang belanja di bagian navigasi [cite: 68, 69]
3. [cite_start]Saat menekan tombol 'tambah ke keranjang' dan memasukkan jumlah barang, produk tersebut harus ditambahkan dalam keranjang belanja dan merubah jumlah produk dalam keranjang belanja [cite: 70]
4. [cite_start]Halaman keranjang belanja dapat diakses melalui icon keranjang belanja di bagian navigasi [cite: 71]
5. [cite_start]Halaman keranjang belanja harus memberikan informasi nama produk, jumlah yang dibeli dan harga [cite: 72]
6. [cite_start]Halaman keranjang belanja harus memiliki tombol "checkout" untuk lanjut ke proses pembelian [cite: 73]

[cite_start]Skenario Pengujian [cite: 74]
1. [cite_start]Buka Excel dan buatlah kolom sesuai contoh pada Tael 1. [cite: 75]
2. [cite_start]Buat 1 kasus uji positif dan 1 kasus Uji negatif [cite: 76]
3. [cite_start]Hasil perancangan kasus uji [cite: 77]

| Fitur | ID | Description | Type | Pre-Condition | Test Step | Test Data | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|---|---|---|---|
| Keranjang Belanja | TC01 | Memeriksa apakah pelanggan dapat dengan sukses menambahkan produk ke keranjang belanja | Positif | Pengguna sudah mengakses halaman daftar produk | 1. Klik tombol "Tambahkan ke Keranjang dan masukkan nilai 1 pada kolom jumlah untuk produk yang dipilih. 2. Perhatikan icon keranjang belanja di bilah navigasi untuk melihat apakah menampilkan jumlah barang yang benar (seharusnya 1). 3. Klik ikon keranjang belanja untuk melihat isi keranjang belanja. 4. Verifikasi haliwa halaman keranjang belanja menampilkan produk yang telah ditambahkan beserta detailnya seperti nama, harga, dan jumlah. | | 1.Setelah mengklik Tambahkan ke Keranjang," icon keranjang belanja menampilkan "1" untuk menunjukkan jumlah barang di dalamnya. 2. Halaman keranjang belanja menampilkan produk yang ditambahkan beserta detailnya. | | |
| | TCD2 | menguji ketika seorang pelanggan muncotia menambahkan produk ke dalam keranjang belanja dengan memasukkan jumlah negatif atau nol. | Negatil | Pengguna sudah mengakses halaman daftar produk | 1. Klik tombol "Tambahkan ke Keranjang dan masukkan nilai O pada kolam jumlah untuk produk yang dipilih. 2. Perhatikan icon keranjang belanja di bilah navigasi untuk melihat apakah menampilkan jumlah barang yang benar (seharusnya 11. 3. Klik ikon kerarijang belanja untuk melihat isi keranjang belanja. 4. Verifikasi baliwa halaman keranjang belarija menampilkan produk yang telah ditambahkan beserta detailnya seperti nama, harga, dan jumlah. | | 1. Sistem menampilkan peringatan bahwa jumlah barang harus lebih besar dart 0 2. Barang tidak berhasil ditambahkan pada keranjang | | |
[cite_start][cite: 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 108, 109]

[cite_start]5.3.2 Membuat Bug report berdasarkan kasus uji yang telah dibuat [cite: 106]

| No | 1 |
|---|---|
| Title | User berhasil register dengan data tidak lengkap |
| Description | url: test.websistem.com User berhasil mendaftar pada sistem tanpa menginputkan password |
| Platform | Windows 10 Home, Chrome v.117 |
| Step to Reproduce | 1. User memasukkan data nama, email yang benar. 2. User memasukkan data password yang tidak sesuai ketentuan 3. User memilih tombol "register" |
| Expectation | 1. Sistem menampilkan pesan error dan memberikan penanda pada kolom password 2. User gagal mendaftar |
| Priority, Severity | High, Critical |
| Attachment | Foto |
[cite_start][cite: 107, 110]

[cite_start]5.4 Tugas: [cite: 111]
[cite_start]A. Membuat kasus uji menggunakan bantuan tools QASE.io [cite: 112]
[cite_start]Langkah-langkah: [cite: 113]
1. [cite_start]Masuk ke website QASE.io dan buatlah akun (disarankan akun yang free) [cite: 114]
2. [cite_start]Login menggunakan akun yang baru dibuat [cite: 115]
3. [cite_start]Buat Project baru dengan memilih menu "Create new project" [cite: 116]
4. [cite_start]Buat project TRPL-Commerce pada QASE.io dan kasus uji (positif dan negatif) untuk user story dan acceptance criteria pada studi kasus proyek PAD (tiap anggota kelompok membuat kasus uji untuk user story yang berbeda)! [cite: 117, 118]
5. [cite_start]Lakukan pengujian berdasarkan kasus uji yang telah dibuat! [cite: 119]
6. [cite_start]Buatlah bug report untuk bug yang ditemukan! [cite: 120]
(https://help.qase.io/en/articles/5563710-defects) [cite_start][cite: 121]
7. [cite_start]Laporkan dalam bentuk langkah-langkah beserta screenshot tampilan QASE.io! [cite: 122]