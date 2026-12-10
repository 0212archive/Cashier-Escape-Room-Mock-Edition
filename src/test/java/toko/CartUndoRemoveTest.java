package toko;

import static toko.testkit.T.assertEquals;

/** Regresi issue #10: undo setelah remove harus mengembalikan qty asli. */
public class CartUndoRemoveTest {
    public static void testUndoRemoveKembalikanQtyAsli() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 1000, 9));
        Cart cart = new Cart(c);
        cart.add("A1", 3);
        cart.remove("A1");
        cart.undo();
        assertEquals(3000L, cart.subtotal());
    }

    public static void testUndoAddTetapBerfungsi() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 1000, 9));
        Cart cart = new Cart(c);
        cart.add("A1", 2);
        cart.undo();
        assertEquals(0L, cart.subtotal());
    }
}
