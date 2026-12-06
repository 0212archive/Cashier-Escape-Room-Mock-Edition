package toko;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/** Aplikasi terminal sederhana. Output ASCII, pemisah baris "\n". */
public class Main {
    public static void main(String[] args) throws IOException {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 30));
        catalog.add(new Item("C3", "Gula 1kg", 17500, 25));
        catalog.add(new Item("D4", "Kopi 200g", 32000, 10));
        Cart cart = new Cart(catalog);
        OrderQueue orders = new OrderQueue();

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        System.out.print("Perintah: list | add SKU QTY | remove SKU | undo | discount N | receipt | checkout | serve | quit\n");
        String line;
        while ((line = in.readLine()) != null) {
            String[] p = line.trim().split("\\s+");
            try {
                switch (p[0]) {
                    case "list" -> {
                        for (Item i : catalog.sortedByPrice())
                            System.out.print(i.sku() + " " + i.name() + " " + Money.format(i.price()) + "\n");
                    }
                    case "add" -> cart.add(p[1], Integer.parseInt(p[2]));
                    case "remove" -> cart.remove(p[1]);
                    case "undo" -> System.out.print(cart.undo() ? "dibatalkan\n" : "tidak ada riwayat\n");
                    case "discount" -> cart.setDiscountPercent(Integer.parseInt(p[1]));
                    case "receipt" -> System.out.print(Receipt.render(cart, catalog));
                    case "checkout" -> {
                        orders.submit(cart, catalog);
                        cart = new Cart(catalog);
                        System.out.print("masuk antrian (" + orders.waiting() + ")\n");
                    }
                    case "serve" -> System.out.print(orders.serve());
                    case "quit" -> {
                        return;
                    }
                    default -> System.out.print("perintah tidak dikenal\n");
                }
            } catch (RuntimeException e) {
                System.out.print("error: " + e.getMessage() + "\n");
            }
        }
    }
}
