public class classwork{
    public static void main(String args[]){
        Employee em1=new Employee();
        em1.name="Aman";
        em1.department="Computer Science";
        em1.setSalary(1500);
        em1.display();
        em1.displayFullDetails();
    }
}
    class Employee{
        private int salary;
        String department;
        protected String name;
        public String id;
        public void setSalary(int newsalary){ 
            if(newsalary>0){
                this.salary=newsalary;
                System.out.println(salary);
            }
            else{
                System.out.println("Not valid salary");
            }
        }
        public void display(){
            System.out.println("Name : "+ name);
            System.out.println("Salary : "+ salary);
            System.out.println("Department : "+ department);
        }
        private void showsalary(){
            System.out.println(salary);
        }
        public void displayFullDetails(){
            showsalary();
        }//add increament too;
    }