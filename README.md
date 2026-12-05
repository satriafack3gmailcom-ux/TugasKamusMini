# Kamus Mini (Inggris → Indonesia)

Aplikasi kamus sederhana berbasis **GUI Java (Swing)** untuk menerjemahkan kata bahasa Inggris ke bahasa Indonesia. Kosakata disimpan dalam `java.util.HashMap`, dan kata yang tidak ditemukan ditangani dengan **Exception**.

## Daftar Isi

- [Nama Kelompok](#nama-kelompok)
- [Fitur Utama](#fitur-utama)
- [Kosakata Kamus](#Daftar-Kategori-Kosakata)
- [Teknologi yang Digunakan](#teknologi-yang-digunakan)
- [Prasyarat Instalasi](#prasyarat-instalasi)
- [Susunan Project](#susunan-project)
- [Cara Menjalankan](#cara-menjalankan)
- [Contoh Penggunaan](#contoh-penggunaan)
- [Screenshot](#screenshot)
- [Penjelasan Kode](#penjelasan-kode)
- [Kontribusi](#kontribusi)
- [Lisensi](#lisensi)

## Nama Kelompok 
1.Muhammad Satria   Mukti Wibawa 202510370110009

## Fitur Utama

| No | Fitur | Penjelasan |
|----|-------|------------|
| 1 | Pencarian kata lewat GUI | Pengguna mengetik kata Inggris di kolom **Kata**, lalu hasil terjemahan tampil di kolom **Terjemahan**. |
| 2 | Kamus berbasis HashMap | Terdapat **126 kosakata** (Key = kata Inggris, Value = arti Indonesia) sehingga pencarian cepat. |
| 3 | Penanganan Exception | Jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException` dan menampilkan peringatan **"Kata tidak ada di kamus"**. |
| 4 | Tidak peka huruf besar/kecil | `Computer`, `COMPUTER`, dan `computer` menghasilkan terjemahan yang sama. |
| 5 | Spasi berlebih diabaikan | Spasi di awal dan akhir input dibuang dengan `trim()`. |
| 6 | Validasi input kosong | Jika kolom Kata kosong, muncul peringatan **"Masukkan kata terlebih dahulu"**. |
| 7 | Tombol Enter | Pencarian dapat dijalankan dengan tombol **Terjemahkan** atau tombol **Enter**. |
| 8 | Status berwarna | Hijau untuk kata ditemukan, merah untuk peringatan. |

### Daftar Kategori Kosakata

Kamus berisi **126 kosakata** yang dikelompokkan ke dalam **9 kategori**. Seluruh data disimpan di `HashMap<String, String>` pada file `KamusMini.java`.

| No | Kategori | Jumlah | Daftar Kata (Inggris = Indonesia) |
|----|----------|:------:|-----------------------------------|
| 1 | Benda & Tempat | 20 | apple = apel, book = buku, computer = komputer, house = rumah, car = mobil, bicycle = sepeda, school = sekolah, table = meja, chair = kursi, door = pintu, window = jendela, room = kamar, kitchen = dapur, bed = tempat tidur, street = jalan |
| 2 | Orang & Keluarga | 12 | teacher = guru, student = siswa, friend = teman, family = keluarga, mother = ibu, father = ayah, brother = saudara laki-laki, sister = saudara perempuan, child = anak, man = laki-laki, woman = perempuan, baby = bayi |
| 3 | Hewan | 8 | dog = anjing, cat = kucing, bird = burung, fish = ikan, horse = kuda, cow = sapi, chicken = ayam, rabbit = kelinci |
| 4 | Makanan & Minuman | 13 | water = air, food = makanan, rice = nasi, bread = roti, milk = susu, egg = telur, meat = daging, vegetable = sayur, fruit = buah, coffee = kopi, tea = teh, sugar = gula |
| 5 | Alam | 19 | fire = api, tree = pohon, sea = laut, river = sungai, mountain = gunung, forest = hutan, beach = pantai, sun = matahari, moon = bulan, star = bintang, sky = langit, rain = hujan, wind = angin, cloud = awan |
| 6 | Warna | 6 | red = merah, blue = biru, green = hijau, yellow = kuning, black = hitam, white = putih |
| 7 | Kata Sifat | 17 | big = besar, small = kecil, long = panjang, short = pendek, hot = panas, cold = dingin, new = baru, old = lama, good = baik, bad = buruk, beautiful = cantik, happy = senang |
| 8 | Kata Kerja | 20 | run = berlari, walk = berjalan, eat = makan, drink = minum, sleep = tidur, read = membaca, write = menulis, speak = berbicara, listen = mendengarkan, see = melihat, learn = belajar, teach = mengajar, work = bekerja, play = bermain, buy = membeli |
| 9 | Waktu & Lain-Lain | 11 | time = waktu, day = hari, night = malam, morning = pagi, week = minggu, month = bulan, year = tahun, language = bahasa, number = angka, hello = halo, thanks = terima kasih |
| | **Total** | **126** | |

## Teknologi yang Digunakan

| Teknologi | Keterangan |
|-----------|------------|
| Java | Bahasa pemrograman (JDK 11 atau lebih baru) |
| Java Swing (`javax.swing`) | Pembuatan tampilan GUI |
| Java AWT (`java.awt`) | Warna, font, dan tata letak (`GridBagLayout`) |
| `java.util.HashMap` | Penyimpanan kosakata kamus |
| IntelliJ IDEA | IDE untuk pengembangan |
| Git dan GitHub | Version control dan pengumpulan tugas |

## Prasyarat Instalasi

- **JDK 11 atau lebih baru** (sudah diuji dengan OpenJDK 25).
- Cek instalasi Java dengan perintah:

  ```bash
  java -version
  ```

- (Opsional) **IntelliJ IDEA** atau IDE Java lain seperti NetBeans,atau VS Code.
- (Opsional) **Git** untuk mengunduh project lewat terminal.

## Susunan Project

```
java.util.HashMap./
├── KamusMini.java        # seluruh kode program (kamus, exception, GUI, main)
├── README.md             # dokumentasi project
├── LICENSE               # lisensi MIT
└── screenshots/
    └── tampilan-program.png
```

## Cara Menjalankan

### 1. Unduh project

```bash
git clone https://github.com/satriafack3gmailcom-ux/java.util.HashMap..git
cd java.util.HashMap.
```

Atau klik tombol hijau **Kode** di GitHub lalu pilih **Download ZIP**.

### 2. Jalankan lewat terminal

```bash
javac KamusMini.java
java KamusMini
```

### 3. Atau jalankan lewat IntelliJ IDEA

1. Pilih **File > Open**, lalu buka folder project.
2. Buka file `KamusMini.java`.
3. Klik ikon panah hijau di samping `public static void main`, lalu pilih **Run 'KamusMini.main()'**.

## Contoh Penggunaan

1. Jalankan program, maka jendela **Kamus Mini** tampil.
2. Ketik kata bahasa Inggris pada kolom **Kata**.
3. Klik **Terjemahkan** atau tekan **Enter**.
4. Hasil muncul di kolom **Terjemahan**.

| Input | Hasil |
|-------|-------|
| `computer` | Terjemahan: `komputer`, status hijau "Kata ditemukan" |
| `Computer` | Sama dengan di atas (tidak peka huruf besar/kecil) |
| `  book  ` | Terjemahan: `buku` (spasi diabaikan) |
| `keyboard` | Peringatan "Kata tidak ada di kamus", kolom hasil kosong |
| *(kosong)* | Peringatan "Masukkan kata terlebih dahulu" |

## Screenshot

**Kata ditemukan** (input `computer` menghasilkan `komputer`):

![Tampilan program Kamus Mini](https://github.com/satriafack3gmailcom-ux/TugasKamusMini/blob/d1d417f6d8961e826885038b51d833a2b07b7f9d/Screenshot%202026-12-03%20234334.png?raw=true)
## Penjelasan Kode

- **`kamus`** adalah `HashMap<String, String>` yang diisi satu kali di blok `static` dari array pasangan kata memakai `put()`.
- **`terjemahkan(String kata)`** memanggil `kamus.get(...)`. Jika hasilnya `null`, method melempar `KataTidakDitemukanException`.
- **`KataTidakDitemukanException`** adalah exception buatan sendiri (turunan `Exception`) untuk kasus kata tidak ada.
- **`KamusPanel`** adalah tampilan GUI: judul, kolom Kata, kolom Terjemahan (hanya-baca), tombol Terjemahkan, label status, dan footer.
- **`aksiTerjemahkan()`** membaca input, memanggil `terjemahkan()` di dalam `try-catch`, lalu menampilkan hasil atau peringatan.
- **`main()`** membuat `JFrame` melalui `SwingUtilities.invokeLater` dan menampilkan `KamusPanel`.

## Kontribusi

Kontribusi sangat terbuka, misalnya menambah kosakata, memperbaiki bug, atau menambah fitur.

1. **Fork** repository ini.
2. Buat branch baru:

   ```bash
   git checkout -b fitur-baru
   ```

3. Lakukan perubahan, lalu commit:

   ```bash
   git commit -m "Tambah fitur baru"
   ```

4. Push ke branch Anda:

   ```bash
   git push origin fitur-baru
   ```

5. Buka **Pull Request** dan jelaskan perubahan yang dibuat.

## Lisensi

Project ini dirilis di bawah lisensi **MIT**. Lihat file [LICENSE](LICENSE) untuk detail lengkap.

Pastikan perangkat Anda sudah memiliki:

1. **Java Development Kit (JDK)** versi 8 atau lebih baru. Periksa melalui terminal:
   ```bash
   java -version
   javac -version
