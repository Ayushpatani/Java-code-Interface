interface driving{
    void startEngine();
    void endEngine();
}
class Firstclass implements driving{
    public void startEngine(){
        System.out.println("Engine Started");
    }
    public void endEngine(){
        System.out.println("Engine Stopped");
    }

}
public class Interfaces {
public static void main(String[]args){
Firstclass fc=new Firstclass();
fc.startEngine();
fc.endEngine();
}
}
