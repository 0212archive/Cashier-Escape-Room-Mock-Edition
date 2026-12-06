# Issue #5: MyQueue kehilangan elemen setelah pernah kosong

Pelapor: @rina-p
Status: open

```java
MyQueue<Integer> q = new MyQueue<>();
q.enqueue(1);
q.dequeue();
q.enqueue(2);
q.isEmpty();   // true?! padahal baru enqueue 2
```
Di aplikasi: setelah menu 7 (Checkout) dan menu 8 (Layani antrian) sekali, Checkout
berikutnya menambah hitungan antrian tetapi saat dilayani muncul Error.

OS: Windows 10, JDK 17.
