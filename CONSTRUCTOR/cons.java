public class cons{
    public static void main(String args[]){
        Student s1=new Student();
        Student s2=new Student("Ananya");
        Student s3=new Student(23);
        Student s4=new Student("Archie",24);
    }
}
class Student{
    String name;
    int roll;

Student(){
    System.out.println("constructor is called");//non parametrised constructor
}
Student(String name){
    this.name=name;
    System.out.println(name);
}
Student(int roll){
    this.roll=roll;
    System.out.println(roll);
}
Student(String name, int roll){
    this.name=name;
    this.roll=roll;
    System.out.println(name);
    System.out.println(roll);
}//when multiple constructors of same name is called it is called overloading
}