// import java.util.Scanner;

// abstract class Bank {
//     public String Name="myBank";
//     public String IFSC="HDFC2244";

//     public void bankDetails(){
//         System.out.println("Bank name:"+Name+" "+"IFSC Code:"+IFSC);
//     }

//    abstract void Deposit();
//    abstract void Withdraw();
//    abstract void checkBalance();
// }

// class bankService extends Bank {
    
//     private double bal=5000;
//     private int pwd;
//     public double money;

//     public void Deposit(){
//          System.out.println("Enter password:");
//         Scanner s=new Scanner(System.in);
//         pwd=s.nextInt();

//         if (pwd==123) {
//             System.out.println("please enter your amount:");
//             money=s.nextDouble();
//             bal +=money;
//             System.out.println("Deposited Money:"+money);
//             System.out.println("Total Balance:"+bal);
//         }else{
//             System.out.println("password is incorrect....");
//         }

//     }
    
//     public void Withdraw(){
//         System.out.println("Enter password:");
//          Scanner s=new Scanner(System.in);
//          pwd=s.nextInt();
//          if (pwd==123) {
//             System.out.println("please enter your amount");
//             money=s.nextDouble();
//             bal=bal-money;
//             System.out.println("Withdraw Money:"+money);
//             System.out.println("Total balance:"+bal);
//          }else{
//             System.out.println("password is incorrect....");
//         }

//     }

//     public void checkBalance(){
//          System.out.println("Enter password:");
//         Scanner s=new Scanner(System.in);
//         pwd=s.nextInt();
//         if (pwd==123) {
//             System.out.println("Total Balance:"+bal);
//         }else{
//             System.out.println("password is incorrect....");
//         }

//     }
// }

// class Customer {
//     public static void main(String[] args) {
//         bankService b=new bankService();
//         b.bankDetails();
//         int ch;
//         System.out.println("1. Deposite");
//         System.out.println("2. Withdraw");
//         System.out.println("3. checkBalance");

//         Scanner s2=new Scanner(System.in);
        

//         System.out.println("please enter your choice:");
//         ch=s2.nextInt();
        

//         if (ch==1) {
//            b.Deposit(); 
//         } else if (ch==2) {
//             b.Withdraw();
//         }
//         else if (ch==3) {
//             b.checkBalance();
//         } else {
//             System.out.println("Invalid Choice");
//         }
//     }
// }

//
abstract class Animal {
    void legs(){
        System.out.println("animal has four legs");
    }

  abstract  void sound();
  abstract  void eat();
}

class Dog extends Animal {
      
    @Override
    void sound(){
        System.out.println("Dogs are barked");
    }

    void eat(){
        System.out.println("dogs eat meat");
    }
}

class Cow extends Animal {
      @Override
      void sound(){
        System.out.println("ooooow ooooooww oowwwww");

      }

      void eat(){
        System.out.println("Cow eats grass");
      }
}

class absclass {
    public static void main(String[] args) {
        Dog d=new Dog();
        Cow c=new Cow();
        d.sound(); d.eat();
        c.sound(); c.eat();
    }
}