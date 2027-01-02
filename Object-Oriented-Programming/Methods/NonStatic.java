package Methods;
//ALSO KNOWN AS INSTANCE METHOD
public class NonStatic {
    int a = 10;
    int b = 20;

    void sum(){
        int c = a + b;
        System.err.println(c);
    }

    public static void main(String[] args) {
        NonStatic n = new NonStatic();
        n.sum();
    }
}
