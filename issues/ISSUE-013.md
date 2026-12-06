# Issue #13: Cart.add menolak qty 0

Pelapor: @maman-t
Status: open

`cart.add("A1", 0)` melempar `IllegalArgumentException: qty harus positif`.
Saya mau mencatat barang dengan qty 0 sebagai placeholder. Ini bug validasi.

OS: Ubuntu 22.04, JDK 17.
