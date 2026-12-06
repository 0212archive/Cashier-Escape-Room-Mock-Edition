# Issue #2: Barang di katalog hilang kalau jumlahnya lebih dari 3

Pelapor: @siti-r
Status: open

Menjalankan `java Build.java run` lalu mengetik `add A1 2` selalu gagal dengan
`SKU tidak ada: A1`, padahal A1 ada di katalog bawaan (4 barang).

Kalau saya masukkan 100 kunci ke `MyHashMap` lalu `get` satu per satu, sebagian
mengembalikan `null`. Sepertinya terjadi setelah tabel membesar.

OS: Ubuntu 22.04, JDK 17.
