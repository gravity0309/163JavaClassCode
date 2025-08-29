import java.util.Scanner;

class EmployeeEncap{
    private int Acc_balance;
    private int upi_pin=998899;

    public void setBalance(int balance) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Please enter upi pin:");
        int pin=sc.nextInt();
        if(pin==upi_pin){
            Acc_balance=balance;
            System.out.println("Congratulations salary is credited ");
        }
        else{
            System.out.println("salary not credited");
        }
    }
     public void getBalance() {
        Scanner sc=new Scanner (System.in);
        System.out.println("To know the balance please enter upi pin");
        int pin=sc.nextInt();
        if(pin==upi_pin){
            Acc_balance=balance;
            System.out.println("Available balance is:"+Acc_balance);
            return Acc_balance;
        }
        else{
            System.out.println("Wrong pin! Unable to fetch balance");
        }
        return -1;
    }
}

public class encapsulation {
    public static void main(String[] args) {
        EmployeeEncap ee=new EmployeeEncap();
        ee.setBalance(150);
        ee.getBalance();
    }
}
