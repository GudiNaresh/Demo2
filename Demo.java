public class Demo {
    static int n;

    static{
        System.out.println(n);
        System.out.println("this is static blocks");
    }

    public static void demo(){
        System.out.println("this is static methods");
        System.out.println("________________");
    }

    //non static variables
    int n1;
    //non static blocks
   {System.out.println(n1);
        System.out.println("this is non static blocks");
    }
    //non static methos
     public  void demo1(){
        System.out.println("this is non static blocks");
    }

    //constructor
    public Demo(){
        System.out.println("this is construct");

    }
    public static void main(String[] args) {

demo();
Demo d=new Demo();

d.demo1();



        
    }


    
}
