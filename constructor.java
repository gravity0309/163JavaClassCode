public class constructor {
    int id;
    String name;

    constructor(){

    }

    methodcode(int id, String name){

    }

    public void displaymethod(){
    System.out.println( "Hello from display method");
    System.out.println("Details are: " + id+" "+name);
    }

    public static void main(String[] args){
    constructor n1=new constructor();
    n1.id=101;
    n1.name="shakshi";
    n1.displaymethod();
    m2.displaymethod();
    
    }
}