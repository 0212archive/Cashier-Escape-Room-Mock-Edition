# Issue #14: find() mengembalikan 'SKU tidak ada' untuk barang yang baru ditambahkan

Pelapor: @nina-r
Status: open

Setelah `catalog.add(new Item("A1", ...))` sebanyak 4 kali, `catalog.find("A1")`
melempar `NoSuchElementException`. Tiga barang pertama aman.

OS: Windows 10, JDK 17.
