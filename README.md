# CharacterManager

Aplikasi manajemen daftar karakter (*roster*) berbasis arsitektur **MVC** yang dikembangkan secara bertahap dari Java Swing hingga JavaFX. Proyek ini memisahkan aturan bisnis di lapisan **Model**, antarmuka di lapisan **View**, dan koordinasi event di lapisan **Controller**.

---

## Fitur Utama & Aturan Model

* **Model Immutable (`Character`):** Seluruh field (`id`, `name`, `type`, `level`, `hitPoints`, `attackPower`, `mana`) bersifat `private final` dengan getter saja. Perubahan atribut dilakukan dengan membuat instance baru di `CharacterManager`.
* **Kapasitas Roster:** Maksimum `MAX_ROSTER_SIZE = 20` karakter (melempar `IllegalStateException` jika penuh).
* **Aturan Role `MAGE`:** Level maksimum `MAX_MAGE_LEVEL = 60` yang ditegakkan di `CharacterManager.addCharacter(...)` dan `CharacterManager.setCharacterLevel(...)` dengan `IllegalArgumentException`.
* **Validasi Dua Lapis:** Validasi format/kelengkapan di sisi UI dan validasi invarian domain di sisi Model.

---

## TP12 — Layout, UI Responsif & Analisis MVC (Sprint #5)

### Wireframe Tata Letak (`MainWindow v0.5`)

```text
+-----------------------------------------------------------------------+
| [NORTH] Header: CHARACTER MANAGER — ROSTER                            |
|         Statistik (GridLayout 2x2): Total | Lv>=5 | HP | ATK          |
+---------------------------------------------------+-------------------+
| [CENTER] JScrollPane                              | [EAST] Legenda    |
|  +---------------------------------------------+  | (BoxLayout Y_AXIS)|
|  | [Wrapper BorderLayout -> NORTH]             |  | - WARRIOR         |
|  |  +------------------+  +------------------+ |  | - MAGE            |
|  |  | Kartu #1         |  | Kartu #2         | |  | - ARCHER          |
|  |  +------------------+  +------------------+ |  | - HEALER          |
|  |  +------------------+  +------------------+ |  |                   |
|  |  | Kartu #3         |  | Kartu #4         | |  | [Vertical Glue]   |
|  |  +------------------+  +------------------+ |  |                   |
|  +---------------------------------------------+  |                   |
+---------------------------------------------------+-------------------+
| [SOUTH] Bar Status: Total Karakter: 8 | Layout Responsif Aktif   v0.5 |
+-----------------------------------------------------------------------+
```

### Dokumentasi Screenshot
1. **Ukuran Awal (`pack()`):**
   ![Ukuran Awal](Screenshot%202026-11-16%20214431.png)
2. **Jendela Dilebarkan:**
   ![Jendela Dilebarkan](Screenshot%202026-11-16%20214504.png)
3. **Jendela Dikecilkan (Scrollbar Vertikal Tampak):**
   ![Jendela Dikecilkan](Screenshot%202026-11-16%20214948.png)

### Tabel Pengamatan Resize (Prediksi vs Hasil)

| Kondisi Jendela | Prediksi Perilaku Layout | Hasil Aktual Saat Dijalankan |
| :--- | :--- | :--- |
| **Ukuran Awal** | Semua wilayah (`NORTH`, `CENTER`, `EAST`, `SOUTH`) tampil rapi sesuai ukuran awal dan *preferred size* komponen. | Seluruh bagian tampil sesuai prediksi; header, statistik 2x2, 8 kartu karakter dalam 2 kolom, legenda di kanan, serta label `"v0.5"` terlihat jelas. |
| **Jendela Dilebarkan** | Wilayah `CENTER` akan melebar mengisi ruang tambahan, sedangkan panel legenda di `EAST` tetap tertata rapi dengan *vertical glue*. | Sesuai prediksi: ruang `CENTER` melebar mengikuti ukuran jendela dan tinggi kartu tidak memanjang berlebihan karena dibungkus ke `NORTH` panel pembungkus. |
| **Jendela Dikecilkan** | Saat tinggi `CENTER` menyusut lebih kecil dari tinggi daftar kartu, `JScrollPane` akan menampilkan *scrollbar* vertikal. | Sesuai prediksi: *scrollbar* vertikal muncul pada panel daftar karakter dan seluruh kartu tetap dapat digulir. |

### Struktur Panel Bersarang
Aplikasi menggunakan `rootPanel` berlayout `BorderLayout` sebagai wadah utama dengan empat wilayah aktif: `NORTH`, `CENTER`, `EAST`, dan `SOUTH`. Bagian `NORTH` menggabungkan header dan panel statistik (`GridLayout 2x2`), sedangkan bagian `CENTER` menempatkan grid kartu dua kolom di posisi `NORTH` panel pembungkus di dalam `JScrollPane`. Wilayah `EAST` menyusun legenda peran secara vertikal menggunakan `BoxLayout` (`Y_AXIS`) dengan *strut* dan *glue*, sementara wilayah `SOUTH` memakai `BorderLayout` untuk menempatkan teks status di kiri dan `"v0.5"` di kanan.

### Alasan Panel Tambahan & Layout yang Ditolak
Panel tambahan yang dipilih adalah **panel statistik ringkas** menggunakan **`GridLayout(2, 2)`** di bawah header karena keempat informasi ringkasan (`Total Karakter`, `Level >= 5`, `Total HP`, dan `Total ATK`) memiliki porsi yang setara sehingga tampak rapi dalam kotak 2x2. Saya menolak **`FlowLayout`** untuk panel ini karena komponennya cenderung berpindah baris secara tidak konsisten saat lebar jendela berubah.

### Link Analisis Bagian D — TP12 (Google Docs)
* [Analisis GUI & MVC — TP12 (Google Docs)](https://docs.google.com/document/d/1ggPZxv__ukDL2dmZWv-7JK11ZK05elbqGsXBY1PNacE/edit?usp=sharing)

---

## TP14 — Form Input, Validasi & Analisis MVC (Sprint #6)

### Dokumentasi Screenshot Validasi
1. **Error Nama Kosong (Border Merah + Pesan Inline + Fokus Field):**
   ![Error Nama Kosong](screenshots/sprint6-run.png/Screenshot%202026-11-16%20224602.png)
2. **Error Nama Duplikat:**
   ![Error Nama Duplikat](screenshots/sprint6-run.png/Screenshot%202026-11-16%20224643.png)
3. **Sukses Menambahkan Karakter Baru (Kartu Muncul Lewat `refreshList()`):**
   ![Sukses Karakter Baru](screenshots/sprint6-run.png/Screenshot%202026-11-16%20224821.png)

### Penempatan Aturan Validasi Tambahan
1. **Aturan Format Nama (huruf, angka, spasi tunggal; menolak simbol & spasi ganda) — `View` (`CharacterFormPanel.validateName`):**
   Berfokus pada format teks mentah sebelum objek domain dibuat, sehingga validasi berjalan berurutan (kelengkapan → panjang → format → keunikan) dengan umpan balik langsung di form.
2. **Batas Maksimal 20 Karakter & `MAGE` Level 60 — `Model` (`CharacterManager`):**
   Merupakan aturan domain/invarian roster yang wajib terjaga meskipun data ditambahkan dari jalur selain form.

### Tabel Pengujian Validasi (8 Kasus)

| No | Input (`Nama`, `Role`, `Level`) | Hasil Diharapkan | Hasil Nyata | Lapisan Penangkap |
| :- | :--- | :--- | :--- | :--- |
| 1 | `""` (kosong), `WARRIOR`, `10` | Ditolak; border nama merah, fokus kembali ke field nama, pesan kelengkapan tampil. | Sesuai harapan; pesan error kelengkapan tampil, border nama merah, dan fokus kembali ke field nama. | **View** (`CharacterFormPanel`) |
| 2 | `"   "` (spasi saja), `MAGE`, `5` | Setelah `trim()` kosong, ditolak dengan pesan kelengkapan. | Sesuai harapan; input dibersihkan dengan `trim()` lalu ditolak dengan pesan kelengkapan. | **View** (`CharacterFormPanel`) |
| 3 | `"A"`, `ARCHER`, `12` | Ditolak karena panjang nama kurang dari batas minimum (2 karakter). | Sesuai harapan; muncul pesan bahwa panjang nama harus 2–20 karakter. | **View** (`CharacterFormPanel`) |
| 4 | `"Zed@99"`, `WARRIOR`, `15` | Ditolak karena mengandung karakter simbol `@` yang tidak sesuai format. | Sesuai harapan; ditolak oleh aturan format di `validateName` dengan pesan spesifik. | **View** (`CharacterFormPanel`) |
| 5 | `"Arthur"`, `WARRIOR`, `20` | Ditolak karena nama sudah terdaftar di roster. | Sesuai harapan; `isNameTaken()` mendeteksi duplikasi dan menampilkan pesan error. | **View** (`CharacterFormPanel`) |
| 6 | `"Merlin"`, `MAGE`, `65` | Ditolak karena `MAGE` tidak boleh memiliki level di atas 60 (Mini-Challenge). | Sesuai harapan; `CharacterManager` melempar `IllegalArgumentException` dan form menampilkan pesan dari `ex.getMessage()`. | **Model** (`CharacterManager`) |
| 7 | `"Valkyrie"`, `HEALER`, `105` | Ditolak karena level berada di luar rentang `1–99`. | Sesuai harapan; nilai di luar rentang `1–99` ditolak dan pesan error ditampilkan. | **View / Model** (`JSpinner` & `CharacterManager`) |
| 8 | `"  Orion  "`, `ARCHER`, `25` | Nama di-`trim()` menjadi `"Orion"`, kartu baru langsung tampil via `refreshList()`. | Sesuai harapan; kartu karakter baru muncul di daftar dan statistik/status bar ikut diperbarui. | **Lolos Validasi (Sukses)** |

#### Catatan Perbedaan & Tindakan Perbaikan
* `refreshList()` memanggil `rootPanel.revalidate()` dan `rootPanel.repaint()` agar daftar kartu, panel statistik, dan status bar langsung terbarui.
* `levelSpinner.commitEdit()` dipanggil sebelum membaca nilai spinner untuk memastikan input manual yang gagal di-parse tertangkap sebagai error.

### Kompromi Sementara (Sprint #6)
Pada Sprint #6, `ActionListener` di `CharacterFormPanel` masih memanggil `manager.addCharacter(newChar)` secara langsung sebagai kompromi sementara sebelum pemisahan Controller penuh pada iterasi JavaFX.

### Link Analisis Bagian D — TP14 (Google Docs)
* [Analisis Input & Validasi MVC — TP14 (Google Docs)](https://docs.google.com/document/d/1i3PItcTh8meCkmxqnIrHgi42e921HnH0aq2_eSJBA-Y/edit?usp=sharing)

---

## TP19 — Event Handling: Mouse, Key, Listener & Analisis MVC (Sprint #8)

Implementasi **CharacterManagerFX v0.8** menggunakan JavaFX dengan pemisahan handler, listener, dan aturan bisnis di Model.

### Dokumentasi Screenshot
1. **Counter nama aktif (`n/20`):** `docs/screenshots/tp19-counter.png`
2. **Kartu hover:** `docs/screenshots/tp19-hover.png`
3. **Kartu terpilih dengan status detail:** `docs/screenshots/tp19-selected.png`
4. **Filter aktif dengan header `"n dari total"`:** `docs/screenshots/tp19-filter.png`

### Perilaku Buatan Sendiri
* **Perilaku:** *(isi deskripsi perilaku tambahan yang kamu buat, misalnya shortcut keyboard / highlight / reset cepat)*
* **Event & Lapisan:** *(jelaskan event JavaFX yang digunakan dan pembagian tanggung jawab di View, Controller, dan Model)*

### Peta Handler

| Event | Node | Cara Mendaftar | Method |
| :--- | :--- | :--- | :--- |
| `ActionEvent` | `saveButton` | FXML (`onAction="#handleSave"`) | `handleSave()` |
| `ChangeListener<String>` | `nameField.textProperty()` | `addListener(...)` | Listener counter `n/20`, enable/disable `saveButton`, & hapus error |
| `KeyEvent` (`PRESSED`) | `nameField` | FXML (`onKeyPressed="#handleNameKey"`) | `handleNameKey(KeyEvent)` |
| `MouseEvent` (`ENTERED`) | Kartu karakter | `setOnMouseEntered(...)` | Handler hover masuk (tidak menimpa kartu terpilih) |
| `MouseEvent` (`EXITED`) | Kartu karakter | `setOnMouseExited(...)` | Handler hover keluar |
| `MouseEvent` (`CLICKED`) | Kartu karakter | `setOnMouseClicked(...)` | Handler pilih / batal pilih / klik ganda |
| `ActionEvent` | `filterCombo` | FXML (`onAction="#handleFilter"`) | `handleFilter()` |
| `ActionEvent` | Tombol Hapus | FXML (`onAction="#handleDelete"`) | `handleDelete()` |

### Tabel Uji TP19 (15 Kasus)

| No | Aksi | Hasil Diharapkan | Hasil Nyata | Konsep Event yang Diuji |
| :- | :--- | :--- | :--- | :--- |
| 1 | Ketik 1 karakter di `nameField` | Counter `1/20`, tombol Simpan aktif | *(isi hasil)* | `ChangeListener` (`textProperty`) |
| 2 | Kosongkan `nameField` via `clear()` | Counter `0/20`, tombol Simpan nonaktif | *(isi hasil)* | `ChangeListener` programmatic trigger |
| 3 | Ketik > 20 karakter | Counter & validasi menolak batas | *(isi hasil)* | `ChangeListener` & validasi |
| 4 | Tekan `ESC` di `nameField` | Form ter-reset via `resetForm()` | *(isi hasil)* | `KeyEvent` (`KeyCode.ESCAPE`) |
| 5 | Klik Simpan dengan data valid | Karakter tersimpan, form reset, list update | *(isi hasil)* | `ActionEvent` & refresh MVC |
| 6 | Klik Simpan dengan nama duplikat | Error tampil, tidak tersimpan | *(isi hasil)* | Validasi `validateName()` |
| 7 | Hover kartu biasa | Border/style hover muncul | *(isi hasil)* | `MouseEvent` (`ENTERED` / `EXITED`) |
| 8 | Klik kartu | Kartu terpilih, detail & tombol Hapus aktif | *(isi hasil)* | `MouseEvent` (`CLICKED`, `count == 1`) |
| 9 | Hover kartu yang sudah terpilih | Style terpilih tidak tertimpa | *(isi hasil)* | State guard + `MouseEvent` |
| 10 | Klik kartu terpilih lagi (batal pilih) | Seleksi batal, tombol Hapus nonaktif | *(isi hasil)* | Selection toggle & `disable` |
| 11 | Klik ganda kartu | Nama tersalin ke `nameField` + fokus pindah tanpa merusak seleksi | *(isi hasil)* | `MouseEvent` (`getClickCount() == 2`) |
| 12 | Klik Hapus saat ada seleksi | `removeCharacter(String)` jalan, list update | *(isi hasil)* | Delegasi Model & `ActionEvent` |
| 13 | Pilih role di `filterCombo` | List terfilter via `findByType()`, header `"n dari total"` | *(isi hasil)* | `ActionEvent` & null safety |
| 14 | Perilaku buatan sendiri #1 | *(isi ekspektasi)* | *(isi hasil)* | *(isi konsep)* |
| 15 | Perilaku buatan sendiri #2 | *(isi ekspektasi)* | *(isi hasil)* | *(isi konsep)* |

### Regresi Matriks v0.7
* **Status:** *(Lulus / Perlu Perbaikan)*
* **Catatan & Perbaikan:** *(ringkas hasil regresi dan perbaikan yang dilakukan)*

### Link Analisis Bagian D — TP19 (Google Docs)
* [Analisis Event Handling — TP19 (CharacterManagerFX v0.8)](https://docs.google.com/document/d/1wU_h95RdcwyIntrBJHicxQNTP_Koq1Qv8aLEw_FBp54/edit?usp=drivesdk&ouid=104044751971294766021)