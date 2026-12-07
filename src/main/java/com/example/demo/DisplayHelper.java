package com.example.demo;


import org.springframework.data.domain.Page;

import java.util.List;

public class DisplayHelper {
    public static <T> void printList(List<T> items){
        if(items.isEmpty()){
            System.out.println("il y a rien à afficher");
        }
        else{
            for(T item : items){
                System.out.println(item);
            }
        }
    }

    public static <T> void printItems(T item){
        if(item == null){
            System.out.println("il y a rien à afficher");
        }
        else {
            System.out.println(item);
        }
    }

    public static <T> void  printPage(Page<T> page, int currentPage){
        if(page.isEmpty()){System.out.println("il y a rien à afficher");}
        else{
            System.out.println("_____ page "+ (currentPage + 1) +" / " + page.getTotalPages() + "___________");
            printList(page.getContent());
        }

    }
}
