import java.util.Scanner;

// public class second {
//      public static void main(String[] args){
//         int a,b,c;
//         System.out.println("Enter Two Number:");

//         Scanner s=new Scanner (System.in);
//         a=s.nextInt();
//         b=s.nextInt();
//         c=a+b;

//         System.out.print("Sum of two number is: " +c);
//          }
// }


// public class second {
//     public static void main(String args[]){
//         int pwd;
//         System.out.println("Enter Yourt Password:");
//         Scanner obj=new Scanner(System.in);

//         pwd=obj.nextInt();

//         if(pwd==2345){
//             System.out.println("Your name is Lucky");
//             System.out.println("your age is 23");
//         } else {
//             System.out.println("Your password is incorrect");
//         }
//     }
// }

// public class second {
//     public static void main(String arga[]){
//         int age;
//         System.out.println("Please enter Your age:");
//         Scanner obj=new Scanner(System.in);
//         age=obj.nextInt();
//         if(age>=18){
//             System.out.println("You can Vote!");
//         }else if (age>=12) {
//             System.out.println("Children can Vote!");
//         }else {
//             System.out.println("You can't Vote!");
//         }
//     }
// }

// public class second{
//     public static void main(String args[]){
//         int num;
//         System.out.println("enter a number:");
//         Scanner obj=new Scanner(System.in);
//         num=obj.nextInt();

//         // for(int i=1;i<=10;i++){
//         //     System.out.println(num+"*"+i+"="+num*i);
//         // }

//         while(num > 0){
//             if (num % 2==0) {
//                 System.out.println("Even Number");
//                 break;
//             }else {
//                 System.out.println("Odd number");
//                 break;
//             }
            
//         }
//     }
// }

// class second{
//     public static void main(String[] args) {
//         int a,b,c,ch;
//         System.out.println("Enter Your Number:");
//         Scanner obj=new Scanner(System.in);
//         a=obj.nextInt();
//         b=obj.nextInt();

//          System.out.println("Enter Your Choice:");
//          ch=obj.nextInt();

//          switch(ch){
//             case 1:c=a+b;
//             System.out.println("Addtion:"+c);
//             break;

//             case 2:c=a-b;
//             System.out.println("Subtraction:"+c);
//             break;

//             case 3:c=a*b;
//             System.out.println("MultiPlication:"+c);
//             break;

//             default :System.out.println("Invalid Choice");
//          }

//     }
// }

class second{
    public static void main(String[] args) {
        int a=10,b=20,c=15;
        int r=(a>b)?(a>c?a:c):(b>c?b:c);
        System.out.println("greatest number is :"+r);
    }
}