package lesson19;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample {


    public static void main(String[] args) {
        Set<Integer> nums = new TreeSet<>();

        nums.add(9);
        nums.add(3);
        nums.add(8);


        for (int num : nums) {
            System.out.println(num);
        }
    }
}
