package Methods;
class casio{
    void add(int i, int j){
        System.out.println(i+j);
    }

    void add(int i, int j, int k){
        System.out.println(i+j+k);
    }

    void add(double i, double j){
        System.out.println(i+j);
    }
}

public class MethodOverloading {
    public static void main(String args[]){
        casio obj = new casio();
        obj.add(1,2);
        obj.add(1,2,3);
        obj.add(4.8,3.9);
    }
}
//MULTIPLE METHODS WITH THE SAME NAME BUT DIFFERENT PARAMETERS