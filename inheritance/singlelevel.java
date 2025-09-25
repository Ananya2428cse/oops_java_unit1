public class singlelevel{
    public static void main(String args[]){
        Fish f1=new Fish();
        f1.breathe();
        f1.eats();
        f1.swim();
    }
}
class Animal{
    String color;
    void eats(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathe");
    }
}
class Fish extends Animal{
    void swim(){
    System.out.println("swim");
    }
}