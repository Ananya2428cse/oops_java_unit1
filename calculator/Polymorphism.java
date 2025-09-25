public class Polymorphism{
    public static void main(String[] args){
        Calculator c1= new Calculator();
        c1.sum(2,7);
        c1.sum(3,7,8);
        c1.sum((float)5.6,(float)7.6);
        Deer d=new Deer();
        d.eats();
        Child_deer cd=new Child_deer();
        cd.eats();
        Employee e1=new Employee("Amrita", "E101", 23344);
        e1.ShowDetails("Amrita",23344);
        Manager m1=new Manager("Gungun", "hello", 765, 101);
            m1.ShowDetails("Gungun","hello",765);
    }
}
class Calculator{
    void sum(int a,int b){//function overloading
        System.out.println(a+b);
    }
    void sum(float a,float b){
        System.out.println(a+b);
    }
    void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
class Animal{
    void eats(){
        System.out.println("Eats everything");
    }
}
class Deer extends Animal{
    void eats(){
        System.out.println("Eats only grass");
    }
}
class Child_deer extends Deer{
    void eats(){
        System.out.print("Eats only soft grass");
    }
}
class Employee{
    String name;
    String id;
    int salary;
Employee(String name,String id,int salary){
    this.name=name;
    this.id=id;
    this.salary=salary;
    System.out.println(name);
    System.out.println(id);
    System.out.println(salary);
}
void ShowDetails(String name,int salary){
    System.out.println(name);
    System.out.println(salary);
}  
void ShowDetails(String name,String id,int salary){
    System.out.println(name);
    System.out.println(salary);
    System.out.println(id);
}  
}
class Manager extends Employee{
    int department;
    Manager(String name, String id, int salary, int department) {
        super(name, id, salary);
        this.department = department;
    }
    void ShowDetails(String name,String id,int salary){
    System.out.println("My name is: "+ name);
    System.out.println(salary);
    System.out.println(id);
    System.out.println("Department ID: " + department);
}  
}
