//1. USING ABSTRACT CLASS
abstract class Linc{
    abstract void ABSdisplay();
}

//2. USING INTERFACE
interface KiKa{
    void INTdisplay();
}

class outer{
    public void meth(){
        Linc l = new Linc(){ //OBJECT CREATED USING ABSTRACT INNER CLASS
            public void ABSdisplay(){ //Method Overriding
                System.out.println("Hello");
            }
        };

        KiKa k = new KiKa(){ //OBJECT CREATED USING INTERFACE
            public void INTdisplay(){ //Method Overriding
                System.out.println("Namaste");
            }
        };

        l.ABSdisplay();
        k.INTdisplay();
    }
}


public class AnonymousInnerClass {
    public static void main(String args[]){
        outer o = new outer();
        o.meth();
    }
}
