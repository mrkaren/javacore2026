package lesson16;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AuthorTest {


    public static void main(String[] args) throws NoSuchMethodException {
        B b = new B();

        Class<? extends B> aClass = b.getClass();

        Method meth = aClass.getDeclaredMethod("meth2");
        meth.setAccessible(true);

        Annotation[] annotations = meth.getAnnotations();
        for (Annotation annotation : annotations) {
            Author author = (Author) annotation;
            System.out.println(author.value());
        }

    }
}
