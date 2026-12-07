package com.example.demo;

import dao.ReserveRepository;
import dao.RoomRepository;
import entite.Room;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;
import utils.ScannerUtils;

import static utils.ScannerUtils.consumeLine;

public class ReserveRoutes {
    private final Map<String, MenuOption> routes = new LinkedHashMap<>();

    public ReserveRoutes(ReserveRepository reserveRepo, RoomRepository roomRepo) {
        routes.put("13", new MenuOption("Réservations - Lister toutes",
                () -> DisplayHelper.printList(reserveRepo.findAll())));
        routes.put("14", new MenuOption("Réservations - Rechercher par salle (ID)", () -> {
            Room room = promptRoomById(roomRepo);
            if (room != null) {
                DisplayHelper.printList(reserveRepo.findReserveByRoom(room));
            }
        }));
        routes.put("15", new MenuOption("Réservations - Rechercher par date", () -> {
            LocalDate date = ScannerUtils.getLocalDate("Date (AAAA-MM-JJ) : ");
            DisplayHelper.printList(reserveRepo.findReserveByDate(date));
        }));
        routes.put("16", new MenuOption("Réservations - Rechercher par capacité exacte", () -> {
            int capacity = ScannerUtils.getInt("Capacité exacte : ");
            consumeLine();
            DisplayHelper.printList(reserveRepo.findReserveByRoomCapacity(capacity));
        }));
        routes.put("17", new MenuOption("Réservations - Rechercher par capacité minimale", () -> {
            int minCapacity = ScannerUtils.getInt("Capacité minimale : ");
            consumeLine();
            DisplayHelper.printList(reserveRepo.findByRoomCapacityGreaterThanEqual(minCapacity));
        }));
        routes.put("18", new MenuOption("Réservations - Créer une réservation", () -> {
            String roomName = ScannerUtils.getString("Nom de la salle : ");
            LocalDate date = ScannerUtils.getLocalDate("Date (AAAA-MM-JJ) : ");
            LocalTime beginning = ScannerUtils.getLocalTime("Heure de début (HH:MM) : ");
            LocalTime end = ScannerUtils.getLocalTime("Heure de fin (HH:MM) : ");

            Long roomId = roomRepo.findRoomIdByName(roomName);
            if (roomId == null) {
                System.out.println("Salle introuvable.");
                return;
            }
            if (reserveRepo.hasConflict(roomId, date, beginning, end)) {
                System.out.println("Conflit d'horaire : créneau déjà réservé.");
                return;
            }

            reserveRepo.insertReserve(roomName, date, beginning, end);
            System.out.println("Réservation enregistrée.");
        }));
        routes.put("19", new MenuOption("Réservations - Supprimer par salle, date et créneau", () -> {
            Room room = promptRoomById(roomRepo);
            if (room != null) {
                LocalDate date = ScannerUtils.getLocalDate("Date (AAAA-MM-JJ) : ");
                LocalTime beginning = ScannerUtils.getLocalTime("Heure de début (HH:MM) : ");
                LocalTime end = ScannerUtils.getLocalTime("Heure de fin (HH:MM) : ");
                reserveRepo.deleteByRoomAndDateAndBeginningAndEnd(room, date, beginning, end);
                System.out.println("Réservation supprimée (si existante).");
            }
        }));
    }

    public Map<String, MenuOption> getRoutes() {
        return routes;
    }

    private Room promptRoomById(RoomRepository roomRepo) {
        long id = ScannerUtils.getLong("ID de la salle : ");
        consumeLine();
        return roomRepo.findRoomById(id);
    }
}