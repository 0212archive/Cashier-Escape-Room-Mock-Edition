# Issue #7: quickSort tidak mengurutkan elemen terakhir sebagian segmen

Pelapor: @gita-m
Status: open

`Sorter.quickSort` memberi hasil hampir terurut tapi ada dua elemen bertukar.

```java
Integer[] a = {9,3,7,1,8,2,6,4,5,0};
Sorter.quickSort(a, Comparator.naturalOrder());
// [0, 1, 2, 3, 4, 5, 6, 8, 7, 9]
```

OS: macOS 13, JDK 17.
