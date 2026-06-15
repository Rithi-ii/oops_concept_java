class College {
    String Name_of_clg ="KGISL";
    int noofclassroom=100;
    int noofdept=5;
}
class Dept extends College{
    String Deptname="Information Technology";
    String Subject="TOC";
    int  noofstudent=68;
}
class Student extends Dept{
    String name;
    String rollno;
}
public class Inherit{
    public static void main(String[] args) {
        Student s1=new Student();
        

        
    }
}
