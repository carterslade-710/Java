class outer{  //outer class
    void show(){
        class Inner{
            void innerdisplay(){ //inner class is local to the method, not visible outside it
                System.out.println("Hello");
            }
        }
        Inner i = new Inner();
        i.innerdisplay();
    }
}

public class LocalInnerClass {
    public static void main(){
        outer o = new outer();
        o.show();
    }
}
