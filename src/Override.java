class Person{
    void act(){
        System.out.println("i am working");
    }

    void run() {
        System.out.println("i am working");
    }
}
class Student extends Person{
    void act(){
        System.out.println("In act(), calling study..");
        study();
    }

    void study() {
        System.out.println("i am studying");
    }
}
public class Override {
    public static void main(String[]args){
        //Person p = new Person();
        //p.act();
        //p.study();

        //Student s = new Student();
        //s.act();

        Person p1 = new Student();
        p1.act();

        Student p2 = (Student)new Person();
        p2.act();




    }

}
