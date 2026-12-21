## TP8 — Character Manager Sprint #3 (MainWindow, Data Dinamis & Analisis MVC)

### 1. Screenshot Aplikasi
- **Sebelum perubahan** (menampilkan daftar karakter awal & label `Rata-rata Level`):
  ![MainWindow Sebelum Perubahan](screenshots/sprint3-run.png/Screenshot%202026-10-22%20134433.png)
- **Sesudah perubahan** (membuktikan nilai `Rata-rata Level` ikut berubah setelah data/level diubah):
  ![MainWindow Sesudah Perubahan](screenshots/sprint3-run.png/Screenshot%202026-10-22%20135148.png)

### 2. Aliran Data & Kaitannya dengan Prinsip MVC
- Aliran data dimulai dari `Main` yang menginisialisasi objek dan mendaftarkan karakter ke `CharacterManager`.
- `Character` berperan sebagai **Model** (merepresentasikan data dan aturan validasi atribut), sedangkan `CharacterManager` berperan sebagai pengelola koleksi/logika aplikasi (menangani CRUD dan perhitungan statistik seperti rata-rata level).
- `MainWindow` berperan sebagai **View** yang mengambil data dari `CharacterManager` lalu merendernya secara dinamis melalui loop ke `JTable` beserta `JLabel` `Rata-rata Level`.
- Pemisahan ini menjaga tampilan tetap terpisah dari penyimpanan dan pengolahan data sesuai prinsip **MVC**.

### 3. Daftar Karakter (Termasuk Karakter Baru & Alasan Pemilihan)
Berikut adalah daftar 5 karakter yang dimuat di dalam aplikasi (disesuaikan dengan `CharacterType`: `WARRIOR`, `MAGE`, `ARCHER`, `HEALER`):
- **Arjuna** (`WARRIOR`, Level 5) — Keseimbangan HP dan attack power untuk lini depan.
- **Merlin** (`MAGE`, Level 3) — Fokus serangan jarak jauh / sihir.
- **Athena** (`ARCHER`, Level 4) — Fleksibilitas serangan dan mobilitas.
- **Valeera** (`WARRIOR`, Level 5) — Karakter tambahan untuk variasi komposisi ofensif (ganti ke tipe lain jika enum di repo sudah ditambah).
- **Malganis** (`HEALER`, Level 7) — Karakter tambahan untuk daya tahan tim (ganti ke tipe lain jika enum di repo sudah ditambah).

### 4. Laporan Analisis Lengkap
Link Google Docs Analisis GUI & MVC: https://docs.google.com/document/d/1ggPZxv__ukDL2dmZWv-7JK11ZK05elbqGsXBY1PNacE/edit?usp=sharing