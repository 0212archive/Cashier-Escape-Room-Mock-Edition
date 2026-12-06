# Issue #10: Undo setelah remove hanya mengembalikan 1 barang

Pelapor: @joko-p
Status: open

```java
cart.add("A1", 3);
cart.remove("A1");
cart.undo();
cart.subtotal();   // 1000, seharusnya 3000 (qty 3 kembali)
```
Undo setelah `add` berfungsi normal. Hanya undo atas `remove` yang salah.

OS: macOS 14, JDK 17.
