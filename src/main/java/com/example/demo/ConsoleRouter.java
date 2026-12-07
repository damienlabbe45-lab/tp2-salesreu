package com.example.demo;

import dao.RoomRepository;
import dao.ReserveRepository;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import utils.ScannerUtils;

public class ConsoleRouter {
    private final Map<String, MenuOption> routes = new LinkedHashMap<>();
    private final AtomicBoolean running = new AtomicBoolean(true);

    public ConsoleRouter(RoomRepository roomRepo, ReserveRepository reserveRepo) {
        routes.putAll(new RoomRoutes(roomRepo, reserveRepo).getRoutes());
        routes.putAll(new ReserveRoutes(reserveRepo, roomRepo).getRoutes());
        routes.put("q", new MenuOption("Quitter", () -> running.set(false)));

        ScannerUtils.getInstance();
        runLoop();
        ScannerUtils.closeScanner();
    }

    private void runLoop() {
        while (running.get()) {
            printMenu();
            String choice = ScannerUtils.getString("Votre choix : ").trim().toLowerCase();
            MenuOption option = routes.get(choice);
            if (option == null) {
                System.out.println("Option invalide.");
                continue;
            }
            try {
                option.action().run();
            } catch (Exception e) {
                System.out.println("Erreur lors de l'exécution : " + e.getMessage());
            }
            if (!"q".equals(choice)) {
                ScannerUtils.getString("\nAppuyez sur Entrée pour revenir au menu...");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== MENU ===");
        routes.forEach((key, opt) -> System.out.println("[" + key + "] " + opt.label()));
    }
}