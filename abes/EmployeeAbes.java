package abes;
import Kiet.*;

public class EmployeeAbes extends EmployeeKiet {
    
    public static void main(String[] args) {
        //EmployeeAbes k=new EmployeeAbes();
        EmployeeKiet k=new EmployeeKiet();
        k.Emp_name="Subhi";
        k.Emp_id=111;
        k.salary=200000;
        k.organization="ABC GROUPS";

        k.employeedetails();
    }
}
