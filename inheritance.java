// class Students {
//     int rollNo,marks;
//     String Name;

//     void input(){
//         System.out.println("Please Enter roll name & marks:");
//     }
// }

// class Lucky extends Students {
//     void Disp(){
//         rollNo=1;
//         marks=70;
//         Name="Lucky";
//         System.out.println("name:"+Name+" "+"roll no:"+rollNo+" "+"marks:"+marks);
//     }
//     public static void main(String[] args) {
//         Lucky l=new Lucky();
//         l.input();
//         l.Disp();
//     }
// }

//multilevel inheritance
// class A {
//     int a,b,c;
//     void add(){
//         a=100;
//         b=200;
//         c=a+b;
//         System.out.println("Add:"+c);
//     }

//     void sub(){
//         a=300;b=200;
//         c=a-b;
//         System.out.println("Sub:"+c);
//     }
// }

// class B extends A {
//     void mul(){
//         a=10;b=20;
//         c=a*b;
//         System.out.println("mul:"+c);
//     }
// }

// class C extends B {
//     void div(){
//         a=100;b=10;
//         c=a/b;
//         System.out.println("Div:"+c);
//     }
//     public static void main(String[] args) {
//         C obj=new C();
//         obj.add();
//         obj.sub();
//         obj.mul();
//         obj.div();
//     }
// }


//multiple inheritance 
interface A {
    void show();
}

interface  B {
    void show();
}

class Multiple implements A,B {

   public void show(){
        System.out.println("interface A and B");
    }
    public static void main(String[] args) {
        Multiple m=new Multiple();
        m.show();
    }

}