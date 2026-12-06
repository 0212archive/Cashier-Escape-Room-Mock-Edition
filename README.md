# Toko Mock (repositori latihan code review)

Aplikasi kasir terminal kecil dengan struktur data buatan sendiri
(`MyHashMap`, `AvlMap`, `MyStack`, `MyQueue`) dan sorting buatan sendiri
(merge, quick, bubble). Uang selalu dalam rupiah bulat (`long`).

Ini versi **mock**: 20 issue di folder `issues/` dan 10 pull request di
folder `prs/` (tiap PR punya branch bernama konvensional, mis.
`bugfix/hashmap-remove-size`).

## Posisi peserta

Peserta adalah **kontributor biasa**, bukan maintainer. Tugasnya hanya
menilai issue dan PR yang sudah ada — bukan memelihara repo atau memutuskan
kebijakan repositori.

## Menjalankan

Butuh JDK 17 atau lebih baru (bukan JRE). Tanpa Maven, tanpa dependensi.
Jalankan dari root repo, perintahnya sama di Windows, macOS, dan Linux:

    java Build.java test      # kompilasi dan jalankan semua tes
    java Build.java run       # jalankan aplikasi kasir (menu angka)

Di aplikasi cukup ketik nomor menu lalu Enter (1 = Lihat katalog, 2 = Tambah
barang, ... 0 = Keluar). Memilih barang juga dengan nomor, bukan mengetik teks.

Catatan: `keys()` pada `MyHashMap` tidak dijamin berurutan. Untuk urutan
menaik pakai `AvlMap`.

## Tugas

Telaah issue dan PR. Untuk tiap PR, tentukan: terima, tolak, atau minta
perubahan, dan dukung dengan bukti (tes yang gagal, kasus uji, atau
penjelasan). Aturan struktur data buatan sendiri ada di `CONTRIBUTING.md`.

Tidak perlu mengedit kode kecuali sebagai bukti bahwa PR gagal atau berhasil.
Hasil ulasan disampaikan ke penguji test, tidak langsung di-repo ini.
