import javax.swing.plaf.metal.MetalBorders.ScrollPaneBorder;

public class Employeecopyconstructor {
    int Emp_id;
    String Emp_name;
    
    Employeecopyconstructor(int i, String name){
        Emp_id=i;
        Emp_name=name;
    }

    Employeecopyconstructor (Employeecopyconstructor s ){
        Emp_id=s.Emp_id;
        Emp_name=s.Emp_name;
    }
    void printInfo(){
        System.out.println("Details of Employee are: "+ Emp_id + Emp_name);
    }

    public static void main(String[] args) {
        Employeecopyconstructor a = new Employeecopyconstructor(101, "Sakshi");
        a.printInfo();

        Employeecopyconstructor copy = new Employeecopyconstructor(a);
        copy.printInfo();

        copy.Emp_id=200;
        System.out.println("Detials after changing the value:");
        copy.printInfo();
        a.printInfo();

        // Employeecopyconstructor copy;
        // copy=a;
        // copy.printInfo();

        // copy.Emp_id=2;
        // copy.Emp_name="Divya";
        // System.out.println("Details after change by copy:");
        // copy.printInfo();
        // a.printInfo(); 
    }
}
