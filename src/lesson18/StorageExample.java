package lesson18;

public class StorageExample {

    public static void main(String[] args) {

        Storage<String> stringStorage = new Storage<>();

        stringStorage.add("poxos");
        stringStorage.add("petros");

        String first = stringStorage.getByIndex(0);
        System.out.println("First : " + first);
        stringStorage.print();

        Storage<Integer> integerStorage = new Storage<>();


        integerStorage.add(6);
        integerStorage.add(7);


    }
}
