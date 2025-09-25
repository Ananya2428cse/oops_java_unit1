public class employeetest{
    public static void main(String args[]){
        Employee e1=new Employee();
        Employee e2=new Employee("Gargi",234);
        Employee e3=new Employee("Archie",2235,3876798);
        Employee e4=new Employee(334,88);
    }
}
class Employee{
    String name;
    int id;
    int salary;
    Employee(){
        System.out.println("This is employee detail");
    }
    Employee(String name,int id){
        this.name=name;
        this.id=id;
        System.out.println("name; "+name);
        System.out.println("id: "+id);
    }
    Employee(String name, int id,int salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
        System.out.println(name);
        System.out.println(id);
        System.out.println(salary);
    }
    Employee(int id,int salary){
        this.salary=salary;
        this.id=id;
    }
    Employee(Employee e4){
        this.salary=e4.salary;
        this.id=e4.id;
    }
}