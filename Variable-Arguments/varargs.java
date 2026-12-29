public class varargs {

    static void show(int...x){
        for(int a:x){
            System.out.println(a);
        }
    }

    static void display(int y, int...x){
        System.out.println(y);
        for(int j:x){
            System.out.println(j);
        }
    }
    public static void main(String args[]){
        show(10,20,30,40,50);
        System.out.println("--------------");
        display(10,20,30,40,50,60,70,80,90);
    }
}
