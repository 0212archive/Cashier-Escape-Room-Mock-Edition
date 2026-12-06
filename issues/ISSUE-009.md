# Issue #9: Total setelah diskon salah untuk subtotal yang bukan kelipatan 100

Pelapor: @intan-s
Status: open

Subtotal Rp150, diskon 10%: seharusnya Rp135, di aplikasi Rp140.

```java
cart.add("X", 1);          // harga 150
cart.setDiscountPercent(10);
cart.total();              // 140
```
Kalau subtotalnya kelipatan 100, hasilnya benar.

OS: Ubuntu 22.04, JDK 17.
