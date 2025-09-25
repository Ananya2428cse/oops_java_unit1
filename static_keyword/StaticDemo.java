public class StaticDemo{
    int num=10;//in method area
    void greet(){
        System.out.println("Hi I am Ananya");
    }
    public static void main(String args[]){
        int x;//in static area
        String hi="Hello";
        StaticDemo st1=new StaticDemo();//in heap area
        st1.greet();
    }
}