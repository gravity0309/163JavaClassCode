abstract class College{
    abstract void Register();
    abstract void Infrastructure();
    abstract void Students();
    abstract void Staff();
    void medicalfacility(){
        System.out.println("Medical Facilities are optional" );
    }
}
class KIET extends College{
    void Register(){
      System.out.println("Kiet is REgistered with AKTU");
    }
    void Infrastructure(){
      System.out.println("Kiet has digial classroom");
    }
    void Students(){
      System.out.println("Admissions through councelling");
    }
    void Staff(){
      System.out.println("Kiet has well trained Staff");
    }
    void medicalfacility(){
      System.out.println("Kiet has it own hospital inside campus");
    }
  }

public class Abstractexample {
    public static void main(String[] args) {
        College cg;
    cg = new KIET();
    cg.Register();
    cg.Infrastructure();
    cg.Students();
    cg.Staff();
    cg.medicalfacility();
  }
}
