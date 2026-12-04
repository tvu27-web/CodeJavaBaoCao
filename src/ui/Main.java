package ui;

import service.ContactManager;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    private static final String DATA_FILE = "data/contacts.dat";

    public static void main(String[] args) {
        // Tự động chuyển Console Windows sang UTF-8 trước khi in tiếng Việt
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            try {
                new ProcessBuilder("cmd", "/c", "chcp 65001 > nul").inheritIO().start().waitFor();
            } catch (Exception ignored) {
            }
        }

        // Đảm bảo xuất tiếng Việt UTF-8 rõ nét trên cửa sổ Console
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        ContactManager manager = new ContactManager(DATA_FILE);
        manager.loadData();

        ConsoleMenu menu = new ConsoleMenu(manager);
        menu.start();
    }
}