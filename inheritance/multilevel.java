public class multilevel{
        public static void main(String args[]){
            mammal m1=new mammal();
            m1.walk();
            monkey mo1=new monkey();
            mo1.skin();
        }
}
class Animal{
    void eats(){
        System.out.println("eats");
    }
    void walk(){
        System.out.println("walks on four legs");
    }
}
class mammal extends Animal{
    void skin(){
        System.out.println("Has skin");
    }
}
class monkey extends mammal{
    void jump(){
        System.out.println("Jumps");
    }
}
