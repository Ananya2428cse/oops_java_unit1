public class singlelevel{
    public static void main(String args[]){

    }
}
class Employee{
    String name;
    int id;
    int salary;
    //non parameterised constructor
    public Employee(){
        System.out.println("details");
    }
    void setEmployeeDetails(String name,int id,int salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    void displayDetails(){
        System.out.println(name);
        System.out.println(id);
        System.out.println(salary);
    }
}
class manager extends Employee{

}
