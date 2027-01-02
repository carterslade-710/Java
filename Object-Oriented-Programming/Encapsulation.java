//NOT ENCAPSULATION, CONSTRUCTOR EXAMPLE

class Rectangle{
    private int length;
    private int breadth;

    public Rectangle(){ //constructor1 without parameters (non-parameterised)
        length = 1111;
        breadth = 10;
    }

    public Rectangle(int l, int b){ //contructor2 with parameters (parameterised) - replacement for default
        length = l;
        breadth = b;
    }

    void display(){
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + length*breadth);
        System.out.println("Perimeter: " + 2*(length + breadth));
    }
}

public class Encapsulation{
    public static void main(String args[]){
        Rectangle r = new Rectangle(); //contructor1 created for r
        r.display();

        Rectangle rec = new Rectangle(10,15); //constructor created for rec
        rec.display();
    }
}