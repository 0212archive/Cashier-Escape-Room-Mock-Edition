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

Karena bukan contributor internal, wajib **fork** repo ini dulu ke akun
GitHub pribadi, baru clone fork-nya dan ngedit di sana. Pull request
dikirim dari fork masing-masing ke repo asli.

## Gameplay

1. Fork repo ini ke akun GitHub pribadi.
2. Clone fork-nya, buat **branch baru per task** dari `main` (mis.
   `bugfix/hashmap-remove-size`), lalu edit kode dan tambah tes.
3. Push branch ke fork-nya, lalu kirim **pull request** dari fork ke repo
   asli yang menutup (closes) satu atau lebih issue.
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

## Peranmu

Kamu adalah **kontributor**, bukan maintainer. Kamu tidak bisa merge atau menutup
PR; repo dipegang dosen. Yang boleh kamu lakukan:

1. **Perbaiki bug dengan PR sendiri.** Fork repo, buat branch dari `main`, perbaiki,
   dan sertakan tes regresi. Ini yang paling bernilai.
2. **Laporkan bug baru** lewat issue (OS, versi JDK, langkah, hasil).
3. **Beri tanggapan di PR dan issue orang lain.** Kalau menurutmu sebuah PR bawaan
   salah, bantahanmu harus membawa tes yang gagal di branch PR itu. Argumen tanpa
   tes tidak dihitung.

Yang dinilai: maksimal 5 PR milikmu yang terbaru.

## Aturan kode

Lengkapnya ada di `CONTRIBUTING.md`. Ringkasan:

- Struktur data inti harus buatan sendiri. Tes melarang `HashMap`,
  `TreeMap`, `Stack`, `ArrayDeque`, `LinkedList`, `Queue`, `Deque`, dan
  sejenisnya di `src/main/java`.
- Uang memakai `long` rupiah. Jangan pakai `double` atau `float`.
- Output aplikasi ASCII saja dan memakai `"\n"` eksplisit.
- Baca/tulis file selalu dengan `StandardCharsets.UTF_8`.

## Tugas

Tugas nyata adalah ngedit kode: buat **branch baru per task** dari `main`,
perbaiki bug, tambah tes, lalu kirim pull request yang menutup (closes) satu
atau lebih issue. Boleh juga buat counter PR terhadap PR lama — perbaiki dengan
cara berbeda atau batasi cakupan perubahan.
