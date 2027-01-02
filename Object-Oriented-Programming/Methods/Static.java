package Methods;

public class Static {
    static int a = 90;
    static int b = 120;

    static void sum(){
        int c = a + b;
        System.out.println(c);
    }

    public static void main(String args[]){
        Static.sum();
    }
}
//CAN ALSO PASS ARGUMENTS