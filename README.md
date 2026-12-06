# Toko Mock (repositori latihan code review)

Aplikasi kasir terminal kecil dengan struktur data buatan sendiri
(`MyHashMap`, `AvlMap`, `MyStack`, `MyQueue`) dan sorting buatan sendiri
(merge, quick, bubble). Uang selalu dalam rupiah bulat (`long`).

Ini versi **mock**: 20 issue di folder `issues/` dan 10 pull request di
folder `prs/` (tiap PR punya branch bernama konvensional, mis.
`bugfix/hashmap-remove-size`).

## Posisi peserta

Peserta adalah **kontributor biasa**, bukan maintainer. Tidak memelihara
repo dan tidak memutuskan kebijakan repositori, tapi **berhak ngedit kode dan
membuat pull request**.

## Gameplay

1. Buka issue di `issues/` atau lihat PR yang sudah ada di `prs/`.
2. Clone repo, buat branch baru dari `main`, lalu edit kode dan tambah tes.
3. Kirim **pull request** yang menutup (closes) satu atau lebih issue.
4. boleh juga buat **counter PR** terhadap PR lama — perbaiki dengan cara
   berbeda atau batasi cakupan perubahan.
5. Setiap PR sebaiknya membawa tes regresi yang gagal sebelum perbaikan.

## Menjalankan

Butuh JDK 17 atau lebih baru (bukan JRE). Tanpa Maven, tanpa dependensi.
Jalankan dari root repo, perintahnya sama di Windows, macOS, dan Linux:

    java Build.java test      # kompilasi dan jalankan semua tes
    java Build.java run       # jalankan aplikasi kasir (menu angka)

Di aplikasi cukup ketik nomor menu lalu Enter (1 = Lihat katalog, 2 = Tambah
barang, ... 0 = Keluar). Memilih barang juga dengan nomor, bukan mengetik teks.

Catatan: `keys()` pada `MyHashMap` tidak dijamin berurutan. Untuk urutan
menaik pakai `AvlMap`.

## Aturan kode

Lengkapnya ada di `CONTRIBUTING.md`. Ringkasan:

- Struktur data inti harus buatan sendiri. Tes melarang `HashMap`,
  `TreeMap`, `Stack`, `ArrayDeque`, `LinkedList`, `Queue`, `Deque`, dan
  sejenisnya di `src/main/java`.
- Uang memakai `long` rupiah. Jangan pakai `double` atau `float`.
- Output aplikasi ASCII saja dan memakai `"\n"` eksplisit.
- Baca/tulis file selalu dengan `StandardCharsets.UTF_8`.

## Tugas

Telaah issue dan PR yang sudah ada. Untuk tiap PR, tentukan: terima, tolak,
atau minta perubahan, dan dukung dengan bukti (tes yang gagal, kasus uji, atau
penjelasan).

Tugas nyata adalah ngedit kode: buat branch dari `main`, perbaiki bug, tambah
tes, lalu kirim pull request yang menutup (closes) satu atau lebih issue. Boleh
juga buat counter PR terhadap PR lama — perbaiki dengan cara berbeda atau
batasi cakupan perubahan.
