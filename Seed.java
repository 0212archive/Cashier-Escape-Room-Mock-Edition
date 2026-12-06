import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Membuat 20 issue dan 10 pull request di GitHub dari folder issues/ dan prs/.
 * Butuh GitHub CLI (gh) yang sudah login, dan branch pr-001..pr-010 sudah di-push.
 *
 *   java Seed.java                       repo dari folder ini (gh repo view)
 *   java Seed.java OWNER/REPO            repo tertentu
 *   java Seed.java --create NAMA         buat repo baru (private), push semua branch, lalu seed
 *   opsi: --public  --force  --dry-run
 *   --only-prs: lewati issue (pakai bila issue sudah terbuat tetapi PR gagal)
 */
public class Seed {
    static boolean dry;

    public static void main(String[] args) throws Exception {
        List<String> a = new ArrayList<>(Arrays.asList(args));
        dry = a.remove("--dry-run");
        boolean force = a.remove("--force");
        boolean onlyPrs = a.remove("--only-prs");
        boolean pub = a.remove("--public");
        int ci = a.indexOf("--create");
        String create = null;
        if (ci >= 0) {
            create = a.get(ci + 1);
            a.remove(ci + 1);
            a.remove(ci);
        }
        if (create != null) {
            run("gh", "repo", "create", create, pub ? "--public" : "--private", "--source=.", "--remote=origin");
            run("git", "push", "origin", "--all");
        }
        String repo = !a.isEmpty() ? a.get(0)
                : dry ? "OWNER/REPO" : out("gh", "repo", "view", "--json", "nameWithOwner", "--jq", ".nameWithOwner").trim();
        String base = dry ? "main"
                : out("gh", "repo", "view", repo, "--json", "defaultBranchRef", "--jq", ".defaultBranchRef.name").trim();

        if (!dry && !onlyPrs) {
            String existing = out("gh", "api", "repos/" + repo + "/issues?state=all&per_page=1", "--jq", "length").trim();
            if (!existing.equals("0") && !force) {
                System.out.print("Repo " + repo + " sudah punya issue/PR. Nomor akan bergeser dan 'Closes #N' salah.\n"
                        + "Pakai repo kosong, atau tambahkan --force bila sadar risikonya.\n");
                System.exit(1);
            }
        }

        int n = 0;
        for (Path f : onlyPrs ? new ArrayList<Path>() : files("issues", "ISSUE-")) {
            n++;
            String[] tb = parse(f);
            String url = createTarget(repo, new String[]{"issue", "create", "--title", tb[0]}, tb[1]);
            System.out.print("issue " + n + ": " + tb[0] + " " + url + "\n");
            Thread.sleep(dry ? 0 : 1500);
        }
        for (Path f : files("prs", "PR-")) {
            String[] tb = parse(f);
            String branch = null;
            for (String line : tb[1].split("\n")) if (line.startsWith("Branch: ")) branch = line.substring(8).trim();
            if (branch == null) throw new IOException("Branch tidak ditemukan di " + f);
            String url = createTarget(repo, new String[]{"pr", "create", "--base", base, "--head", branch, "--title", tb[0]}, tb[1]);
            System.out.print("pr " + branch + ": " + tb[0] + " " + url + "\n");
            Thread.sleep(dry ? 0 : 1500);
        }
        System.out.print("Selesai.\n");
    }

    /** Mengembalikan {judul tanpa nomor, isi}. Handle fiktif ditulis tanpa @ agar tidak memberi notifikasi ke akun GitHub asli. */
    static String[] parse(Path f) throws IOException {
        String text = Files.readString(f, StandardCharsets.UTF_8).replace("\r\n", "\n");
        int nl = text.indexOf('\n');
        String head = text.substring(0, nl);
        String title = head.substring(head.indexOf(": ") + 2).trim();
        String body = text.substring(nl + 1).trim()
                .replaceAll("(?m)^(Pelapor|Penulis): @", "$1: ");
        return new String[]{title, body + "\n\n(Data latihan: nama pengguna fiktif.)\n"};
    }

    static List<Path> files(String dir, String prefix) throws IOException {
        try (Stream<Path> s = Files.list(Path.of(dir))) {
            return s.filter(p -> p.getFileName().toString().startsWith(prefix)).sorted().collect(Collectors.toList());
        }
    }

    static String createTarget(String repo, String[] cmd, String body) throws Exception {
        Path tmp = Files.createTempFile("seed", ".md");
        Files.writeString(tmp, body, StandardCharsets.UTF_8);
        List<String> c = new ArrayList<>(List.of("gh"));
        c.addAll(Arrays.asList(cmd));
        c.addAll(List.of("--repo", repo, "--body-file", tmp.toString()));
        String res = dry ? "(dry-run)" : out(c.toArray(new String[0])).trim();
        if (dry) System.out.print("$ " + String.join(" ", c) + "\n");
        Files.deleteIfExists(tmp);
        return res;
    }

    static void run(String... cmd) throws Exception {
        System.out.print("$ " + String.join(" ", cmd) + "\n");
        if (dry) return;
        int code = new ProcessBuilder(cmd).inheritIO().start().waitFor();
        if (code != 0) throw new IOException("gagal (" + code + "): " + String.join(" ", cmd));
    }

    static String out(String... cmd) throws Exception {
        Process p = new ProcessBuilder(cmd).redirectErrorStream(true).start();
        String s = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        if (p.waitFor() != 0) throw new IOException("gagal: " + String.join(" ", cmd) + "\n" + s);
        return s;
    }
}
