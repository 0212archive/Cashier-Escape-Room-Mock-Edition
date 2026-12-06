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
