final class HRDepartment{
    private String policy="No employee can take more than 30 leaves";
    public void showPolicy(){
        System.out.println(policy);
    }
}
//XX can't extend that means can't extend the child class//
public class Hr_dep{
    public static void main(String args[]){
        HRDepartment hr=new HRDepartment();
        hr.showPolicy();
    }
}
