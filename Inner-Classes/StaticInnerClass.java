class outer{
    static int x = 20;
    int y = 10;
    static class inner{
        void display(){
            System.out.println(x);
        }
    }
}

public class StaticInnerClass {
    public static void main(){
        outer.inner i = new outer.inner();
        i.display();
    }
}
//SIMILAR TO NESTED INNER CLASSES