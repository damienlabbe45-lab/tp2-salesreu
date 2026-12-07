package utils;

import com.example.demo.DisplayHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.function.Function;


public class PaginatorApp {
    private int current_page = 0;
    private int total_page;
    int size = 5;

    private void setSize(int size) {
        if (size > 0) {
            this.size = size;
        }
    }

    private void setCurrent_page(int current_page) {
        if (current_page >= 0) {
            this.current_page = current_page;
        }
    }

    private void setTotal_page(int total_page) {
        if (total_page > 0) {
            this.total_page = total_page;
        }
    }

    public PaginatorApp(int current_page, int total_page, int size) {
        setSize(size);
        setCurrent_page(current_page);
        setTotal_page(total_page);
    }

    public PaginatorApp(int number, int total_page, boolean bool) {
        if(bool){
            setCurrent_page(number);
        }
        else{
            setSize(number);
        }

        setTotal_page(total_page);
    }

    public PaginatorApp(int total_page) {
        setTotal_page(total_page);
    }

    public <T> void navigate(Function<Pageable, Page<T>> fetcher) {
        while (true) {
            Page<T> page = fetcher.apply(PageRequest.of(current_page, size));
            setTotal_page(page.getTotalPages());

            if (page.isEmpty()) {
                System.out.println("Aucun élément à afficher.");
                return;
            }

            DisplayHelper.printPage(page, current_page);

            String choice = ScannerUtils.getString("[n] suivant, [p] précédent, [g] page, [q] quitter : ");
            switch (choice.trim().toLowerCase()) {
                case "n" -> {
                    if (page.hasNext()) {
                        current_page++;
                    } else {
                        System.out.println("Déjà sur la dernière page.");
                    }
                }
                case "p" -> {
                    if (page.hasPrevious()) {
                        current_page--;
                    } else {
                        System.out.println("Déjà sur la première page.");
                    }
                }
                case "g" -> {
                    long target = ScannerUtils.getLong("Numéro de page (1.." + page.getTotalPages() + ") : ");
                    if (target >= 1 && target <= page.getTotalPages()) {
                        current_page = (int) target - 1;
                    } else {
                        System.out.println("Numéro de page invalide.");
                    }
                }
                case "q" -> {
                    return;
                }
                default -> System.out.println("Choix inconnu.");
            }
        }
    }
}
