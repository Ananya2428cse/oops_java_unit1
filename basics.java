public class basics{
    public static void main(String args[]){
        Pen p1=new Pen();
        p1.color="Blue";
        p1.tip=5;
        p1.changeColor("Orange");
        System.out.println(p1.color);
    }
    }
    class Pen{
        String color;
        int tip;
        void changeColor(String changecolor){
            color=changecolor;
        }
        void changeTip(int changetip){
            tip=changetip;
        }
    }
