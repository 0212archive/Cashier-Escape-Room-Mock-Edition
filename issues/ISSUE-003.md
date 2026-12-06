# Issue #3: AvlMap.put() pada kunci yang sudah ada menambah size()

Pelapor: @budi-s
Status: open

```java
AvlMap<Integer,String> m = new AvlMap<>();
m.put(1,"a"); m.put(1,"b");
m.size();   // 2, seharusnya 1
```
Nilainya benar terganti jadi "b", hanya `size()` yang salah.

OS: macOS 14, JDK 21.
