package lesson16;

import lesson15.MyAnnotation;

@Author("petros")
@MyAnnotation
public class B extends A{

    @Author
    public int a = 10;

    @Override
    @Author("petros")
    public void meth() {
        System.out.println("hello 2");
    }

    @Author
    private void meth2(){
        System.out.println("hello from private method");
    }
}
