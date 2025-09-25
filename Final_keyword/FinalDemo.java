
 class Calculator{
        public void show(){
            System.out.println("Calculator");
        }
        public void add(int a,int b){
            System.out.println(a+b);
        }
    }
    class AdvCalc extends Calculator{
        public void show(){
            System.out.println("New adv calculator");
        }
    }
public class FinalDemo{
    public static void main(String args[]){
        final int num=8;
        AdvCalc n1=new AdvCalc();
        n1.add(2,3);
        n1.show();
    }
}

