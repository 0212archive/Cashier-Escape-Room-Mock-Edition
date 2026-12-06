# Issue #6: Merge sort tidak stabil: barang berharga sama tertukar urutannya

Pelapor: @fajar-h
Status: open

`Sorter.mergeSort` seharusnya stabil, tapi elemen dengan kunci sama terbalik
urutannya.

```java
String[][] a = {{"a","1"},{"b","1"},{"c","1"},{"d","0"}};
Sorter.mergeSort(a, Comparator.comparing(x -> x[1]));
// diharapkan d,a,b,c  -> sebenarnya d,c,b,a
```
Dampaknya terlihat di menu 1 (Lihat katalog): barang berharga sama (Minyak dan Gula,
sama-sama Rp17.500) urutannya terbalik dari urutan masukan.

OS: Ubuntu 22.04, JDK 17.
