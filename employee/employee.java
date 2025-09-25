public class employee{
    public static void main(String args[]){
        employeedemo p1=new employeedemo();
        p1.name="Ishan";
        p1.age=36;
        p1.designation="CSR";
        p1.salary=1200;
        p1.salarylpa(1200);
        System.out.println(p1.toatalsalary);
        p1.leaveBalancecalc(1200);
        System.out.println(p1.leaveBalance);
    }
}
class employeedemo{
    String name;
    String id;
    int age;
    String designation;
    int salary;
    int toatalsalary;
    void salarylpa(int salary){
        toatalsalary=salary*12;
    }
    int leaveBalance;
    void leaveBalancecalc(int salary){
        leaveBalance=(salary*12)/100;
    }
}