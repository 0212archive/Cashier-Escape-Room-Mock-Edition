package toko;

import static toko.testkit.T.assertEquals;

/** Regresi format rupiah: padding grup ribuan dan tanda negatif. */
public class MoneyFormatTest {
    public static void testTandaNegatifTidakHilang() {
        assertEquals("-Rp1.500", Money.format(-1500));
        assertEquals("-Rp999", Money.format(-999));
    }

    public static void testGrupRibuanBernol() {
        assertEquals("Rp1.005", Money.format(1005));
        assertEquals("Rp1.000.000", Money.format(1000000));
        assertEquals("Rp12.050.007", Money.format(12050007));
    }

    public static void testNegatifDenganGrupBernol() {
        assertEquals("-Rp1.005", Money.format(-1005));
    }
}
