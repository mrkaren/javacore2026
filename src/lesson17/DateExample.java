package lesson17;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateExample {

    public static void main(String[] args) {
//        Date date = new Date();
//        System.out.println(date);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        String dateStr = "12-11-2025 10:30:00";

        try {
            Date date = sdf.parse(dateStr);
            System.out.println(date);
        } catch (ParseException e) {
            System.out.println("Invalid format, correct format is: dd/MM/yyyy");
        }

//        String dateStr = sdf.format(date);
//        System.out.println(dateStr);

    }
}
