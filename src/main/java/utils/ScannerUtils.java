package utils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ScannerUtils {
    private static Scanner  scanner;

    public synchronized static Scanner getInstance() {
        if(scanner == null){
            scanner =  new Scanner(System.in);
        }
        return  scanner;
    }

    public static void closeScanner(){
        scanner.close();
    }

    public static String getString(String words){
        System.out.print(words);
        while(!scanner.hasNextLine()){
            System.out.print(words);
            scanner.nextLine();
    }
        return scanner.nextLine();
    }

    public static long getLong(String words){
        System.out.print(words);
        while(!scanner.hasNextLong()){
            System.out.print(words);
            scanner.nextLine();
        }
        return scanner.nextLong();
    }

    public static int getInt(String words){
        System.out.print(words);
        while(!scanner.hasNextInt()){
            System.out.print(words);
        scanner.nextLine();
        }
        return scanner.nextInt();
    }

    public static LocalDate getLocalDate(String words) {
        Scanner sc = getInstance();
        while (true) {
            System.out.print(words);
            String input = sc.nextLine().trim();
            try {
                return LocalDate.parse(input); // format attendu par défaut : AAAA-MM-JJ (ex: 2026-12-10)
            } catch (DateTimeParseException e) {
                System.out.println("Format invalide. Utilise AAAA-MM-JJ (ex. 2026-12-10).");
            }
        }
    }

    public static LocalTime getLocalTime(String words) {
        Scanner sc = getInstance();
        while (true) {
            System.out.print(words);
            String input = sc.nextLine().trim();
            try {
                return LocalTime.parse(input); // format attendu par défaut : HH:MM ou HH:MM:SS (ex: 09:30)
            } catch (DateTimeParseException e) {
                System.out.println("Format invalide. Utilise HH:MM (ex. 09:30).");
            }
        }
    }

    public static String chooseString(String words, List<String> list){
        System.out.print(words);
        String result = scanner.nextLine();
        while(!list.contains(result)){
            System.out.print(words);
            result = scanner.nextLine();
        }
        return result;
    }

    public static void consumeLine() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

}

