package lesson15;

public class WrapperExample {

    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);

        meth(223);

        meth(null);

    }

    public static void meth(Integer number) {
        if (number != null) {
            System.out.println(number * 2);
        }
    }
}
