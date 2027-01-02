class Student{
    int id;
    String name;

    public Student(int id, String name){ //PARAMETERISED CONSTRUCTOR
        this.id = id;
        this.name = name;
    }

    Student(Student s){ //COPY CONSTRUCTOR
        this.id = s.id;
        this.name = s.name;
    }
}

public class CopyConstructor {
    public static void main(String args[]){
        Student s1 = new Student(101,"Kenan");
        Student s2 = new Student(s1);

        System.out.println(s2.id + " " + s1.id);
        System.out.println(s2.name + " " + s1.name);
    }
}
