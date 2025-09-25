public class salary{
    public static void main(String args[]){
        employee em1=new employee();
            em1.name="Shadab";
            em1.checksalary(500);
        
        }}
    class employee{
        String name;
        private int salary;
        public void checksalary(int newsalary){
            if(newsalary>0){
                this.salary=newsalary;
                System.out.println(salary);
            }
            else{
                System.out.println("Invalid salary");
            }
        }
    }
