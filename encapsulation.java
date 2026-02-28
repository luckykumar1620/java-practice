import java.util.Scanner;

class Bank {
    private double bal=5000;
    private int pwd;

    public void Deposite(double money){
        System.out.println("Enter password:");
        Scanner s=new Scanner(System.in);
        pwd=s.nextInt();

        if (pwd==123) {
            bal +=money;
            System.out.println("Deposited Money:"+money);
            System.out.println("Total Balance:"+bal);
        }else{
            System.out.println("password is incorrect....");
        }
    }

    public void Withdraw(int money){
         System.out.println("Enter password:");
         Scanner s=new Scanner(System.in);
         pwd=s.nextInt();
         if (pwd==123) {
            bal=bal-money;
            System.out.println("Withdraw Money:"+money);
            System.out.println("Total balance:"+bal);
         }else{
            System.out.println("password is incorrect....");
        }
    }

    public void checkBalance(){
        System.out.println("Enter password:");
        Scanner s=new Scanner(System.in);
        pwd=s.nextInt();
        if (pwd==123) {
            System.out.println("Total Balance:"+bal);
        }else{
            System.out.println("password is incorrect....");
        }
    }
}

class Customer {
    public static void main(String[] args) {
        Bank b=new Bank();
        int ch;
        System.out.println("1. Deposite");
        System.out.println("2. Withdraw");
        System.out.println("3. checkBalance");

        Scanner s2=new Scanner(System.in);
        

        System.out.println("please enter your choice:");
        ch=s2.nextInt();
        

        if (ch==1) {
           b.Deposite(1000); 
        } else if (ch==2) {
            b.Withdraw(2000);
        }
        else if (ch==3) {
            b.checkBalance();
        } else {
            System.out.println("Invalid Choice");
        }
    }
}