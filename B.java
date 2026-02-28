// class A{
    // int a;
    // String name;

    // A(){
    //     // a=0; name=null; //default constructor
    // }


//     //paramitaized constructor
//     int x,y;
//     A(int a,int b){
//         x=a; y=b;
//     }

//     void show(){
//         System.out.println(x+" "+y);
//     }
// }
// public class B {
//     public static void main(String[] args) {
//         A ref=new A(100,200);
//        ref.show(); 
//     }
// }


//copy constructor
// class A {
//     int a;
//     String name;
//     A(){
//         a=10; name="Lucky"; 
//         System.out.println(a+" "+name);
//     }
//     A(A ref){
//        a=ref.a;
//        name=ref.name;
//        System.out.println(a+" "+name);
//     }
// }
// public class B {

//     public static void main(String[] args) {
//         A r=new A();
//         A r2=new A(r);
//     }
// }


// class A {
//     int a;
//     A(){
//         a=10;
//     }
// }

// class B extends A {
//     int a=20;

//     void show(){
//         System.out.println(a);
//         System.out.println(super.a);
//     }
//     public static void main(String[] args) {
//         B r=new B();
//         r.show();
//     }
// }

//super keyword
// class A {
//     A(int a){
//         System.out.println("Hello Claass A");
//     }
// }

// class B extends A{

//     B(){
//         super(100);
//         System.out.println("Hello class A");
//     }
//     public static void main(String[] args) {
//         B ref=new B();
//     }
// }

//This keyword
// class B {
//     int a;
//     B(int a){
//         this.a=a;
//     }
//     void show(){
//          System.out.println(a);
//     }
//     public static void main(String[] args) {
//         B ref=new B(100);
//         ref.show();
//     }
// }

// public class B {

//     B(){
//         this(100);
//     }

//     B(int a){
        
//         System.out.println(a);
//     }

//     public static void main(String[] args) {
//         B ref=new B(100);
        
//     }
// }

//instance vs static blocks
// public class B {

//     B(){
//         System.out.println("Default Constructor");
//     }

//     {
//         System.out.println("Instance blocks");
//     }
//     public static void main(String[] args) {
//         B ref=new B();
//     }
// }

public class B {

    int a=10; static int b=30;

    static {
        System.out.println(" "+b);
    }
    public static void main(String[] args) {
        
    }
}