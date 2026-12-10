package toko;

import toko.ds.MyQueue;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

/** Regresi issue #5: MyQueue kehilangan elemen setelah pernah kosong. */
public class MyQueueResetTest {
    public static void testBisaDipakaiLagiSetelahKosong() {
        MyQueue<String> q = new MyQueue<>();
        q.enqueue("a");
        assertEquals("a", q.dequeue());
        assertTrue(q.isEmpty(), "antrian harus kosong setelah elemen terakhir keluar");

        q.enqueue("b");
        assertEquals(1, q.size());
        assertEquals("b", q.dequeue());
    }

    public static void testFifoTetapJalanSetelahKosong() {
        MyQueue<Integer> q = new MyQueue<>();
        q.enqueue(1);
        q.enqueue(2);
        assertEquals(1, q.dequeue());
        assertEquals(2, q.dequeue());

        q.enqueue(3);
        q.enqueue(4);
        assertEquals(2, q.size());
        assertEquals(3, q.dequeue());
        assertEquals(4, q.dequeue());
    }
}
