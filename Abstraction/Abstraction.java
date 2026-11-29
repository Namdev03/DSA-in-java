package Abstraction;
abstract class Bird{
    abstract void fly();
    abstract void  eat();
}
class Sparrow extends Bird{
  @Override
  void  fly(){
    System.out.println("Sparrow is flying");
  }
  @Override 
  void eat(){
    System.out.println("sparrow is eating");
  }
}
public class Abstraction {
    public static void main(String[] args) {
        Sparrow s= new Sparrow();
        s.fly();
        s.eat();
        }
}