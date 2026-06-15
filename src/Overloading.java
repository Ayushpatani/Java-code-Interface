class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

}

public class Overloading{
    public static void main(String[]args){
        Calculator Ca=new Calculator();
        System.out.println(Ca.add(10,20));

    }
}


