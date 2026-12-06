# Toko Mock (repositori latihan code review)

Aplikasi kasir terminal kecil dengan struktur data buatan sendiri
(`MyHashMap`, `AvlMap`, `MyStack`, `MyQueue`) dan sorting buatan sendiri
(merge, quick, bubble). Uang selalu dalam rupiah bulat (`long`).

Ini versi **mock**: 20 issue di folder `issues/` dan 10 pull request di
folder `prs/` (tiap PR punya branch bernama konvensional, mis. `bugfix/hashmap-remove-size`).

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

Yang dinilai: maksimal 5 PR milikmu yang terbaru. Aturan teknis ada di
`CONTRIBUTING.md`.
