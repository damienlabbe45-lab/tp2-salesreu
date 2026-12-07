package com.example.demo;

import dao.ReserveRepository;
import dao.RoomRepository;
import entite.Room;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import utils.PaginatorApp;
import utils.ScannerUtils;

import static utils.ScannerUtils.consumeLine;

public class RoomRoutes {
    private final Map<String, MenuOption> routes = new LinkedHashMap<>();

    public RoomRoutes(RoomRepository roomRepo, ReserveRepository reserveRepo) {
        routes.put("1", new MenuOption("Salles - Lister toutes (findAll)",
                () -> DisplayHelper.printList(roomRepo.findAll())));
        routes.put("2", new MenuOption("Salles - Navigation paginée", () -> {
            int pageSize = ScannerUtils.getInt("Taille de page : ");
            consumeLine();
            new PaginatorApp(0, 1, pageSize).navigate(roomRepo::findAll);
        }));
        routes.put("3", new MenuOption("Salles - Lister par capacité croissante",
                () -> DisplayHelper.printList(roomRepo.findAllByOrderByCapacityAsc())));
        routes.put("4", new MenuOption("Salles - Lister par capacité décroissante",
                () -> DisplayHelper.printList(roomRepo.findAllByOrderByCapacityDesc())));
        routes.put("5", new MenuOption("Salles - Lister tous les noms",
                () -> DisplayHelper.printList(roomRepo.findAllRooms())));
        routes.put("6", new MenuOption("Salles - Trouver ID par nom", () -> {
            String name = ScannerUtils.getString("Nom de la salle : ");
            DisplayHelper.printItems(roomRepo.findRoomIdByName(name));
        }));
        routes.put("7", new MenuOption("Salles - Disponibles sur une date et un créneau", () -> {
            LocalDate date = ScannerUtils.getLocalDate("Date (AAAA-MM-JJ) : ");
            LocalTime beginning = ScannerUtils.getLocalTime("Heure de début (HH:MM) : ");
            LocalTime end = ScannerUtils.getLocalTime("Heure de fin (HH:MM) : ");
            DisplayHelper.printList(roomRepo.findAvailableRooms(date, beginning, end));
        }));
        routes.put("8", new MenuOption("Salles - Prochaines dates disponibles (30j) sur un créneau", () -> {
            LocalTime beginning = ScannerUtils.getLocalTime("Heure de début (HH:MM) : ");
            LocalTime end = ScannerUtils.getLocalTime("Heure de fin (HH:MM) : ");
            List<Object[]> rows = roomRepo.findRooms(beginning, end);
            List<String> formatted = rows.stream()
                    .map(r -> "Date : " + r[2] + " | ID : " + r[0] + " | Salle : " + r[1])
                    .toList();
            DisplayHelper.printList(formatted);
        }));
        routes.put("9", new MenuOption("Salles - Insérer une salle", () -> {
            String name = ScannerUtils.getString("Nom de la salle : ");
            int cap = ScannerUtils.getInt("Capacité : ");
            consumeLine();
            roomRepo.insert(name, cap);
            System.out.println("Salle insérée.");
        }));
        routes.put("10", new MenuOption("Salles - Modifier une salle par ID", () -> {
            long id = ScannerUtils.getLong("ID de la salle : ");
            consumeLine();
            String name = ScannerUtils.getString("Nouveau nom : ");
            int cap = ScannerUtils.getInt("Nouvelle capacité : ");
            consumeLine();
            roomRepo.update(name, cap, id);
            System.out.println("Salle mise à jour.");
        }));
        routes.put("11", new MenuOption("Salles - Supprimer une salle par ID", () -> {
            long id = ScannerUtils.getLong("ID de la salle à supprimer : ");
            consumeLine();
            roomRepo.deleteRoomById(id);
            System.out.println("Salle supprimée (si existante).");
        }));
        routes.put("12", new MenuOption("Salles - Supprimer une salle par nom", () -> {
            String name = ScannerUtils.getString("Nom de la salle à supprimer : ");
            roomRepo.deleteRoomByName(name);
            System.out.println("Salle supprimée (si existante).");
        }));
    }

    public Map<String, MenuOption> getRoutes() {
        return routes;
    }
}