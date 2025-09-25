public class bank{
    public static void main(){
        Bankaccount acc1=new Bankaccount();
        acc1.username="Ram";
        System.out.println(acc1);
        changepass("hello09");
    }
}
class Bankaccount{
    public String username;
    private String password;
    public void changepass(String newpassword){
        this.password=newpassword;
        System.out.println(password);
    }
}