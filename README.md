# Character Manager - TP5 (Java Visual SIH-6406)

Character Manager adalah aplikasi berbasis konsol Java yang dirancang untuk mengelola data karakter game (seperti Warrior, Mage, Archer, dan Healer) dengan menerapkan konsep Object-Oriented Programming (OOP) seperti enkapsulasi, enum, konstruktor ganda, koleksi (`ArrayList`), Javadoc, dan validasi data.

## Fitur Utama (TP5 / AP6)

- **`addCharacter(Character)`** — Menambahkan karakter baru dengan penolakan otomatis untuk input `null` dan nama duplikat (case-insensitive).
- **`getAllCharacters()`** — Mengembalikan salinan daftar karakter (`new ArrayList<>(characters)`) agar list internal tetap terlindungi.
- **`findById(int)`** — Mencari karakter berdasarkan ID unik.
- **`findByName(String)`** — Mencari karakter berdasarkan nama (tidak sensitif huruf besar/kecil).
- **`findByType(CharacterType)`** — Memfilter daftar karakter berdasarkan tipe/role.
- **`getTotalCharacters()`** — Mengembalikan jumlah total karakter yang terdaftar.
- **`getAverageLevel()`** — Menghitung rata-rata level seluruh karakter (aman dari pembagian nol, mengembalikan `0.0` saat list kosong).
- **`setCharacterLevel(int, int)` & `setCharacterMana(int, int)`** — Memperbarui level dan mana karakter dengan validasi input.
- **`removeCharacter(int)`** — Menghapus karakter berdasarkan ID.
- **`findStrongest()`** — Fitur analitik mandiri untuk mencari karakter dengan nilai `attackPower` terbesar.

## Bagian C — Penjelasan Rasional Fitur Mandiri (`findStrongest`)

Pada kelas `CharacterManager`, ditambahkan fitur analitik mandiri yaitu method `findStrongest()`. Method ini dirancang untuk memindai seluruh karakter yang tersimpan di dalam `ArrayList<Character>` dan mengembalikan objek `Character` yang memiliki nilai `attackPower` terbesar.

Rasionalitas & Penerapan Enkapsulasi:
- **Kegunaan Analitik:** Mempermudah sistem dalam menentukan pemain/karakter terkuat untuk keperluan statistik, arena battle, atau penentuan leaderboard.
- **Penanganan Kasus Khusus (Corner Cases):** Jika daftar karakter (`characters`) berada dalam keadaan kosong, method akan secara aman mengembalikan nilai `null` tanpa menyebabkan crash/`IndexOutOfBoundsException`.
- **Penerapan Enkapsulasi & Reference:** Method ini mengembalikan reference ke objek `Character` yang ada atau `null`. Objek `ArrayList<Character>` utama (`characters`) tetap tersembunyi dengan modifier `private` di dalam `CharacterManager`, sehingga struktur data internal tidak dapat diubah dari luar tanpa melalui mekanisme method yang sah.

## Screenshot Output Terminal

![Screenshot Output](Screenshot%202026-10-17%20101305.png)

## Struktur Folder Project

```text
CharacterManager/
├── Screenshot 2026-10-17 101305.png
├── README.md
└── src/
    ├── Main.java
    └── com/
        └── unpri/
            └── charactermanager/
                └── model/
                    ├── Character.java
                    ├── CharacterManager.java
                    └── CharacterType.java

Nama    : Slavia Praha Husada
Nim     : (253303621221)
Kelas   : Semester 3 Pagi A
Link Google Docs : https://docs.google.com/document/d/1KXVY3-9Y2yK-rjjoAye8Mm0wjhyL0hGETEIEPkdeZYQ/edit?usp=sharing                    