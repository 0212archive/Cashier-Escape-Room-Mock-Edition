# Issue #1: HashMap.remove() tidak mengurangi size()

Pelapor: @andi-w
Status: open

Saya coba hapus kunci dari `MyHashMap`, tapi `size()` tidak berkurang.

Langkah:
```java
MyMap<String,Integer> m = new MyHashMap<>();
m.put("a", 1); m.put("b", 2);
m.remove("a");
System.out.println(m.size());
```
Diharapkan: `1`. Sebenarnya: `2`.

OS: Windows 11, JDK 17.
