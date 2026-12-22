// public class Main {

//     // public static void main(String args[]) {

//     //     int num = 5;
//     //     for (int i = 0; i < 32; i++) {
//     //         num = num << 1;  // Left sift 
//     //         System.out.println(num);
//     //         System.out.println();
//     //     }
//     // }

//     // public static void main(String args[]) {

//     //     int num = 100;
//     //     for (int i = 0; i < 32; i++) {
//     //         num = num >> 1;  // Right sift 
//     //         System.out.println(num);
//     //         System.out.println();
//     //     }
//     // }

// }

// /********************* Even or Odd *************************/
// public class Main {

//     public static void main(String args[]) {

//         int num = 25;
//         if ((num & 1) == 0) {
//             System.out.println("Even");
//         } else {
//             System.out.println("Odd");
//         }

//     }

// }

// /********************* Check Power of 2 *************************/

// public class Main {

//     public static void main(String[] args) {

//         //############################ Fast Way TC: O(1) SC: O(1)
//         // int n = 80;
//         // if (n > 0 && (n & (n - 1)) == 0) {
//         // System.out.println("Power of 2");
//         // } else {
//         // System.out.println("Not Power of 2");
//         // }

//         // ############################  2nd approach TC: O(log n) SC: O(1)
//         // int n = 16;
//         // int count = 0;
//         // while (n != 0) {
//         //     if ((n & 1) != 0) {
//         //         count++;
//         //     }
//         //     n = n >> 1;
//         // }
//         // System.out.println(count);
//         // if (count == 1) {
//         //     System.out.println("Power of 2");
//         // } else {
//         //     System.out.println("Not Power of 2");
//         // }

//         // ############################ TC: O(log n) SC: O(1)
//         // int num = 16;
//         // if (num <= 0) {
//         // System.out.println("Not Power of 2");
//         // return;
//         // }

//         // while (num != 1) {
//         // int digit = num % 2;

//         // if (digit != 0) {
//         // System.out.println("NOt Power of 2");
//         // return;
//         // }

//         // num = num / 2;

//         // }

//         // System.out.println("Power of 2");

//     }
// }

// /******************* Swapping two number ****************** */

// class Main {
//     public static void main(String args[]) {
//         int a = 1;
//         int b = 2;
//         System.out.println("Before Swap valu of " + "A: " + a + ", B: " + b);

//         // ############################ Using Temp Variable TC: O(1), SC: O(1)
//         // int temp = a;
//         // a = b;
//         // b = temp;

//         // ############################ Using XOR Operator TC: O(1), SC: O(1)
//         a = a ^ b;
//         b = a ^ b;
//         a = a ^ b;

//         System.out.println("After Swap valu of " + "A: " + a + ", B: " + b);

//     }
// }
/******************* Find Unique Number (All Others Appear Twice) ****************** */

// class Main {

//     public static int uniqueNum(int arr[]){

//         int uniNum = 0;
//         for(int i = 0; i < arr.length ; i++){
//             uniNum = uniNum ^ arr[i] ;
//         }
//         return uniNum;
//     }
//     public static void main(String args[]) {
//         int[] arr = {1,2,3,4,3,2,1,6,7,6,7};
//        int ans =uniqueNum(arr);
//        System.out.println(ans);

//     }
// }

/******************* Count number of set bits ****************** */

// /******************* Remove Last Set bit ****************** */

// // TC: O(1), SC: O(1)

// public class Main {
//     public static void main(String[] args) {
//         int n = 10;

//         // Remove the rightmost set bit (1)
//         n = n & (n - 1);  // Primary work is remove the last set 

//         System.out.println(n);
//     }
// }

/******************* Get Last Set Bit *******************/

// TC: O(1), SC: O(1)

public class Main {
    public static void main(String[] args) {
        int n = 10;

        // Get the rightmost set bit (1)
        n = n & (-n);

        System.out.println(n);
    }
}

/******************* Count Number of Set Bits *******************/

/******************* Find Missing Number in Array (Using XOR) *******************/

/******************* Find Two Unique Numbers (Others Appear Twice) *******************/

/******************* Check if Number is Power of 4 *******************/

/******************* Convert Decimal to Binary Manually *******************/

/******************* Implement Fast Exponentiation Using Bitwise *******************/

