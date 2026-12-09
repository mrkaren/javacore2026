package lesson19;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class HashMapExample {

    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();

        map.put("poxos", 5);
        map.put("petros", 7);
        map.put("Aram", 7);
        map.put("zaven", 9);
        map.put("boris", 77);

        Set<Map.Entry<String, Integer>> entries = map.entrySet();

        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }
}
