package abes;

public class EmployeeAbes {
    public String Emp_name;
    private int salary;
    protected int Emp_id;
    String organization;

    void employeedetails(){
        System.out.println("Details of Kiet Employees are:"+"\n"+Emp_id+" "+Emp_name+" ");
    }
    
    public static void main(String[] args) {
        EmployeeAbes k=new EmployeeAbes();
        k.Emp_name="Parul";
        k.Emp_id=1;
        k.salary=200000;
        k.organization="ABES";

        k.employeedetails();
    }
}
