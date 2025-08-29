class Employee {
    int id;
    String name;
    String org;
    
    void details(){
        System.out.println("Details are : "+ id + " "+ name+" "+org);
    }
}

class Faculty extends Employee{
    String dept;
    String subject;

    void facultyDetails(){
        System.out.println("Department is :"+dept+"\nsubject is :"+subject);
    }
}

public class InheritanceSingle{
    public static void main(String[] args) {
        Faculty fc= new Faculty ();

        fc.id=102;
        fc.name="Sakshi";
        fc.org="Kiet";
        fc.dept="CSE";
        fc.subject="Java Programming";

        fc.details();
        fc.facultyDetails();
        
    }
}
