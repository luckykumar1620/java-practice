import java.util.Arrays;
import java.util.Scanner;

// class array{
//     public static void main(String[] args) {
//         // int arr[]={2,3,5,7,5};
//         int arr[]=new int[5];
//         System.out.println("Enter Array Elements:");
//         Scanner obj=new Scanner(System.in);
//         for (int i=0;i<5;i++) {
//             arr[i]=obj.nextInt();
//         }
//         Arrays.sort(arr);
//         System.out.print("Sorted Array elements:"+" ");
//         for (int i : arr) {
//             System.out.print(i+" ");
//         }
//     }
// }

public class array {
    public static void main(String[] args) {
        int arr[][] = new int[2][2];

        System.out.println("Entrer array Elements");
        Scanner Obj = new Scanner(System.in);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = Obj.nextInt();
            }
        }

        System.out.println("Matrix Elements");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
        }
    }
}