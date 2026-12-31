package Interfaces;

interface Test1{
    void method1();
    void method2();
}

class Test2 implements Test1{
    public void method1(){
        System.out.println("Hello");
    }
    public void method2(){
        System.out.println("Namaste");
    }
}

public class Example {
    public static void main(String args[]){
        Test1 t1 = new Test2();
        t1.method1();
        t1.method2();

        Test2 t2 = new Test2();
        t2.method1();
        t2.method2();
    }
}
