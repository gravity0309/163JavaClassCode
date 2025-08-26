package kiet;

public class EmployeeKiet {
   
    public String Emp_name;
    private int salary;
    protected int Emp_id;
    String organization;

    void employeedetails(){
        System.out.println("Details of Kiet Employees are:"+"\n"+Emp_id+" "+Emp_name+" "+salary+" "+organization);
    }
    
    public static void main(String[] args) {
        EmployeeKiet k=new EmployeeKiet();
        k.Emp_name="Parul";
        k.Emp_id=1;
        k.salary=200000;
        k.organization="KIET GROUPS";

        k.employeedetails();
    }
}
