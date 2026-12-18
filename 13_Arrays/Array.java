
/************************   1D Array *************************/

// import java.util.Scanner;

// public class Array {

//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);

//         // Declaration
//         int brr[];

//         //Allcation
//         brr = new int[3];

//         int arr[] = { 11, 12, 13 };
//         // System.out.println(arr[0]);
//         // System.out.println(arr[1]);
//         // System.out.println(arr[2]);
//         int arrLength = brr.length;

//         for (int i = 0; i < arrLength; i++) {
//             brr[i] = sc.nextInt();
//         }

//         int min = Integer.MAX_VALUE;
//         for (int num : brr) {
//             if (num < min) {
//                 min = num;
//             }
//         }
//         System.out.println(min);

//     }

// }

/************************ 2D Array *************************/
import java.util.Scanner;
public class Array {

    public static void main(String args[]) {

        // Declaration
        // int arr[][];

        // //Allcation
        // arr = new int[2][3];

        // // Initialisation
        // int[][] brr = {
        //         { 1, 2, 3 },
        //         { 2, 3, 4 } };

        // int rLength = brr.length;
        // int cLength = brr[0].length;
        // for (int i = 0; i < rLength; i++) {
        //     for (int j = 0; j < cLength; j++) {
        //         System.out.print(brr[i][j] + " ");
        //     }
        //     System.out.println();
        // }


        // // Initialisation
        // int[][] brr = {
        //         { 1, 2},
        //         { 2 },
        //         { 2, 3, 4 } };

        // int rLength = brr.length;
        // for (int i = 0; i < rLength; i++) {
            
        //     int cLength = brr[i].length;
        //     for (int j = 0; j < cLength; j++) {
        //         System.out.print(brr[i][j] + " ");
        //     }
        //     System.out.println();
        // }

       
        int arr[][] = new int[2][3];
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < arr.length; i++){
            for(int j =0; j < arr[i].length; j++){
                arr[i][j] = sc.nextInt();

            }
        }
        // for(int i=0; i < arr.length; i++){
        //     for(int j = 0; j < arr[i].length; j++){
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        int sum = 0;
        for(int i=0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                sum = sum + arr[i][j];
            }
            System.out.println();
        }
        System.out.println(sum);


    }

}