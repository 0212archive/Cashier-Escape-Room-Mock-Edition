package toko;

import static toko.testkit.T.assertEquals;

/** Regresi diskon: pembulatan integer dan contoh dari issue #9/#15. */
public class DiscountRoundingTest {
    public static void testDiskonBukanKelipatan100() {
        Catalog c = new Catalog();
        c.add(new Item("X", "x", 105, 1));
        Cart cart = new Cart(c);
        cart.add("X", 1);
        cart.setDiscountPercent(10);
        assertEquals(95L, cart.total());
    }

    public static void testDiskon150SepuluhPersen() {
        Catalog c = new Catalog();
        c.add(new Item("X", "x", 150, 1));
        Cart cart = new Cart(c);
        cart.add("X", 1);
        cart.setDiscountPercent(10);
        assertEquals(135L, cart.total());
    }

    public static void testDiskon350TigaPuluhPersen() {
        Catalog c = new Catalog();
        c.add(new Item("X", "x", 350, 1));
        Cart cart = new Cart(c);
        cart.add("X", 1);
        cart.setDiscountPercent(30);
        assertEquals(245L, cart.total());
    }
}
