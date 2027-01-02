class casio{
    int num1;
    int num2;
    String operation;

    public casio(){
        num1 = 0;
        num2 = 0;
        operation = "Nothing";
    }

    public casio(int i){
        num1 = i;
    }

    public casio(int i, int j){
        num1 = i;
        num2 = j;
    }

    public casio(int i, int j, String s){
        num1 = i;
        num2 = j;
        operation = s;
    }

    void display(){
        System.out.println(num1);
        System.out.println(num2);
        System.out.println(operation);
    }
}

public class ConstructorOverloading {
    public static void main(String args[]){
        casio obj1 = new casio();
        obj1.display();

        casio obj2 = new casio(2);
        obj2.display();

        casio obj3 = new casio(4,5);
        obj3.display();

        casio obj4 = new casio(8,9,"ADD");
        obj4.display();
    }
}
//CONTSTRUCTOR OVERLOADING - CONSTRUCTORS WITH DIFFERENT PARAMETERS