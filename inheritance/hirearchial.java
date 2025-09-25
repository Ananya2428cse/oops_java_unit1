public class hirearchial{
        public static void main(String args[]){
            Fish f1=new Fish();
            f1.eats();
            Bird b1=new Bird();
            b1.breathe();
            b1.parrot();
        }
}
class Animal{
    void eats(){
        System.out.println("Eats");
    }
    protected void breathe(){
        System.out.println("breathe");
    }
}
class Fish extends Animal{
    void swim(){
        System.out.print("swim");
    }
}
class Bird extends Animal{
    void parrot(){
        System.out.println("Parrot is green");
    }
}