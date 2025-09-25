public class EmployeeDemo{
    public static void main(String args[]){
        Employee candidate=new Employee();
        candidate.name="Ishan";
        candidate.id=1234;
        candidate.salary=2300;
        candidate.department="Manager";
        candidate.designation="CSR";
        candidate.leaveBalance=20;
        candidate.displayInfo();

    }
}
    class Employee{
        String name;
        int id;
        double salary;
        String department;
        String designation;
        int leaveBalance;
        public void displayInfo(){
            System.out.println("Employee details");
            System.out.println("Name: "+ name);
            System.out.println("Id: "+ id);
        }
    }