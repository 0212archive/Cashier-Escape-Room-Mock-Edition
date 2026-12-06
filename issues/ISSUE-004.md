# Issue #4: AvlMap tidak seimbang untuk urutan 1, 3, 2

Pelapor: @dewi-k
Status: open

Mohon dicek: memasukkan 1, 3, 2 ke `AvlMap` menghasilkan `height()` = 3.
Pohon AVL dengan 3 node semestinya tingginya 2.

Insert urutan lain (mis. 3, 1, 2) tingginya benar, jadi ini hanya terjadi
untuk pola tertentu. Untuk 127 kunci tingginya juga melebihi batas AVL.

OS: Ubuntu 24.04, JDK 17.
