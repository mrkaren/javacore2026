package lesson18;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CollectionExample {

    public static void main(String[] args) {
        List<String> namesList = new ArrayList<>();
        namesList.add("Poxos");
        namesList.add("petros");

        for (String name : namesList) {
            System.out.println(name);
        }


        List<String> namesLinkedList = new LinkedList<>();
        namesLinkedList.add("poxos");
        namesLinkedList.add("petros");

        System.out.println(namesLinkedList);



    }
}
