# Kamus Mini (Inggris → Indonesia)

Aplikasi desktop berbasis **Java Swing** untuk menerjemahkan kosakata Bahasa Inggris ke Bahasa Indonesia secara cepat menggunakan struktur data `java.util.HashMap`. Proyek ini dibuat untuk memenuhi tugas implementasi GUI Java dan penanganan *exception* dengan dokumentasi lengkap.

## Tampilan Program

<!-- Seret dan lepas file screenshot program ke baris ini saat mengedit di GitHub -->
[preview.png]

## Fungsionalitas Wajib (Ketentuan Tugas)

1. **Pencarian Arti Kata Menggunakan Input GUI**
   - Pengguna memasukkan kata Bahasa Inggris pada kolom input **Kata** (`JTextField`), lalu menekan tombol **Terjemahkan** atau tombol **Enter**.
   - Aplikasi menormalisasi input (`kata.trim().toLowerCase()`) agar tidak sensitif terhadap huruf kapital maupun spasi berlebih, lalu mencari artinya di dalam `HashMap<String, String>`.
   - Jika ditemukan, arti kata langsung tampil pada kolom **Terjemahan** disertai status hijau `Kata ditemukan`.

2. **Implementasi Penanganan Exception (`get(k) == null`)**
   - Aplikasi mendefinisikan *custom exception* bernama `KataTidakDitemukanException`.
   - Pada metode `terjemahkan(String kata)`, hasil `kamus.get(...)` diperiksa terlebih dahulu. Jika nilainya `null`, program melempar `KataTidakDitemukanException` dengan pesan **`"Kata tidak ada di kamus"`**.
   - Blok `try-catch` pada `aksiTerjemahkan()` menangkap *exception* tersebut lalu menampilkan peringatan **`Kata tidak ada di kamus`** pada label status berwarna merah serta kotak dialog peringatan (`JOptionPane.WARNING_MESSAGE`).

## Fitur Utama

- **Pencarian Instan (`HashMap`):** Menyimpan **126 pasangan kosakata** (Inggris → Indonesia) dalam 9 kategori dengan kompleksitas pencarian $O(1)$.
- **Antarmuka Ramah Pengguna:** Tata letak rapi menggunakan `GridBagLayout` dengan kolom hasil bersifat *read-only* (`setEditable(false)`).
- **Validasi Input Kosong:** Jika pengguna menekan **Terjemahkan** saat kolom masih kosong, program menampilkan peringatan `"Masukkan kata terlebih dahulu"`.
- **Dukungan Tombol Enter:** Pencarian dapat dipicu langsung dari keyboard tanpa harus mengklik tombol.

### Daftar Kategori Kosakata

| Kategori | Jumlah Kata | Contoh |
| :--- | :---: | :--- |
| Benda & Tempat | 20 | `apple`, `book`, `computer`, `house` |
| Orang & Keluarga | 12 | `teacher`, `student`, `friend`, `family` |
| Hewan | 8 | `dog`, `cat`, `bird`, `rabbit` |
| Makanan & Minuman | 13 | `water`, `rice`, `coffee`, `bread` |
| Alam | 19 | `fire`, `tree`, `mountain`, `sun` |
| Warna | 6 | `red`, `blue`, `green`, `yellow` |
| Kata Sifat | 17 | `big`, `small`, `happy`, `difficult` |
| Kata Kerja | 20 | `run`, `read`, `learn`, `write` |
| Waktu & Lain-lain | 11 | `time`, `morning`, `hello`, `thanks` |

## Teknologi yang Digunakan

- **Java (JDK)** — Bahasa pemrograman utama.
- **Java Swing & AWT** — Pembangunan GUI (`JFrame`, `JPanel`, `JTextField`, `JButton`, `JLabel`, `JOptionPane`, `GridBagLayout`).
- **Java Collections (`java.util.HashMap`)** — Penyimpanan dan pencarian kosakata berbasis *key-value*.
- **IntelliJ IDEA** — Lingkungan pengembangan (*IDE*).

## Prasyarat Instalasi

Pastikan perangkat Anda sudah memiliki:

1. **Java Development Kit (JDK)** versi 8 atau lebih baru. Periksa melalui terminal:
   ```bash
   java -version
   javac -version
