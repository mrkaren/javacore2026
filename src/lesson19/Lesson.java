package lesson19;

import java.util.Objects;

public class Lesson {

    private String name;
    private String tutor;
    private double price;

    public Lesson(String name, String tutor, double price) {
        this.name = name;
        this.tutor = tutor;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTutor() {
        return tutor;
    }

    public void setTutor(String tutor) {
        this.tutor = tutor;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Lesson lesson = (Lesson) o;
        return Double.compare(price, lesson.price) == 0 && Objects.equals(name, lesson.name) && Objects.equals(tutor, lesson.tutor);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(name);
        result = 31 * result + Objects.hashCode(tutor);
        result = 31 * result + Double.hashCode(price);
        return result;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "name='" + name + '\'' +
                ", tutor='" + tutor + '\'' +
                ", price=" + price +
                '}';
    }
}
