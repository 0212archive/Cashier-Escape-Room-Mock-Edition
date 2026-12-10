package toko;

/** Uang selalu dalam rupiah bulat (long). Tidak memakai locale. */
public final class Money {
    private Money() {}

    /** 1500 -> "Rp1.500"; -1005 -> "-Rp1.005". */
    public static String format(long rupiah) {
        long n = Math.abs(rupiah);
        StringBuilder sb = new StringBuilder();
        do {
            long group = n % 1000;
            n /= 1000;
            if (n > 0) sb.insert(0, pad3(group)).insert(0, '.');
            else sb.insert(0, group);
        } while (n > 0);
        return (rupiah < 0 ? "-Rp" : "Rp") + sb;
    }

    /** Format tiga digit tanpa Locale, mis. 5 -> "005", 50 -> "050". */
    private static String pad3(long group) {
        if (group < 10) return "00" + group;
        if (group < 100) return "0" + group;
        return Long.toString(group);
    }
}
