 class Employee{
    String name;
    int salary;
    Employee(String name,int salary){
        this.name=name;
        this.salary=salary;
    }
    public final void Calculate_bonus(){
        System.out.println("The bonus is : "+(salary/10)*100);
    }
}
class Manager extends Employee{
    Manager(String name, int salary){
        super(name,salary);}
        //XX System.out.println("The bonus is : "+(salary/50)*100);
    void approved_leave(){
        System.out.println("Ur bonus is approved");
    }
}
public class empl{
    public static void main(String args[]){
        Employee hr=new Employee("Ram",300000);
        hr.Calculate_bonus();
        Manager m1=new Manager("Rahul",300000);
        m1.Calculate_bonus();
        m1.approved_leave();
    }
}
