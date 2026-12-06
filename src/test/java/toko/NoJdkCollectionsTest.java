package toko;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static toko.testkit.T.assertTrue;

/** Aturan proyek: struktur data inti harus buatan sendiri. Jalankan dari root repo. */
public class NoJdkCollectionsTest {
    private static final Pattern BANNED = Pattern.compile(
        "java\\.util\\.(HashMap|TreeMap|LinkedHashMap|HashSet|TreeSet|Stack|ArrayDeque|LinkedList|Queue|Deque|PriorityQueue|Vector|Hashtable|\\*)");

    public static void testTidakPakaiKoleksiJdkTerlarang() throws IOException {
        List<Path> files;
        try (Stream<Path> s = Files.walk(Path.of("src", "main", "java"))) {
            files = s.filter(p -> p.toString().endsWith(".java")).collect(Collectors.toList());
        }
        for (Path f : files) {
            String text = Files.readString(f, StandardCharsets.UTF_8);
            assertTrue(!BANNED.matcher(text).find(), f + " memakai koleksi JDK terlarang");
        }
    }
}
