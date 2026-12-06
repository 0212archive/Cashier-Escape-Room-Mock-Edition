# Panduan Kontribusi

## Aturan kode
- Struktur data inti harus buatan sendiri. Tes `NoJdkCollectionsTest`
  melarang `HashMap`, `TreeMap`, `Stack`, `ArrayDeque`, `LinkedList`,
  `Queue`, `Deque`, dan sejenisnya di `src/main/java`.
- Uang memakai `long` rupiah. Jangan pakai `double` atau `float`.
- Output aplikasi ASCII saja dan memakai `"\n"` eksplisit.
- Baca/tulis file selalu dengan `StandardCharsets.UTF_8`.

## Melapor bug
Sertakan: OS, versi JDK, langkah reproduksi, hasil yang diharapkan, dan
hasil sebenarnya (salin output).

## Menulis tes
- Tes harus deterministik dan tidak bergantung pada OS atau locale mesin.
  Simulasikan kondisinya, misalnya dengan `Locale.setDefault(...)`.
- Satu PR sebaiknya membawa tes regresi yang gagal sebelum perbaikan.
- Tes diletakkan di `src/test/java/toko/` dengan nama berakhiran `Test`
  dan berisi method `public static void testXxx()`.

## Alur kontributor
1. Fork repo ini, lalu clone fork-mu.
2. Buat branch dari `main` dengan nama konvensional, mis. `bugfix/queue-reset-tail`
   atau `feature/save-csv`.
3. Perbaiki, tambahkan tes, jalankan `java Build.java test` sampai hijau.
4. Push ke fork-mu dan buka PR ke repo ini. Tulis `Closes #N` bila PR menutup issue.
5. Kamu tidak bisa merge. Maintainer yang menilai dan me-merge.

## Membantah PR orang lain
Komentar "ini salah" saja tidak cukup. Buktikan dengan tes yang gagal:

    git fetch origin pull/<nomor-PR>/head:review/pr-<nomor-PR>
    git checkout review/pr-<nomor-PR>
    # tambahkan tes yang gagal di kode PR itu, lalu push ke fork-mu

Lalu tulis komentar di PR tersebut berisi tautan ke branch-mu dan perintah untuk
menjalankan tesnya. Bantahan yang tesnya tidak gagal di branch PR itu tidak dihitung.
