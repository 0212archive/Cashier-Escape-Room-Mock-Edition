# Issue #2: Barang di katalog hilang kalau jumlahnya lebih dari 3

Pelapor: @siti-r
Status: open

Menjalankan `java Build.java run` lalu memilih menu 1 (Lihat katalog) hanya menampilkan
1 barang, padahal katalog bawaan berisi 4 barang. Barang yang tidak tampil tidak bisa dibeli.

Kalau saya masukkan 100 kunci ke `MyHashMap` lalu `get` satu per satu, sebagian
mengembalikan `null`. Sepertinya terjadi setelah tabel membesar.

OS: Ubuntu 22.04, JDK 17.
