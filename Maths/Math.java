// public class Math {

//     public static int reverseNum(int num){

//         int rev = 0;
//         while(num != 0){
//             int digit = num % 10;
//             rev = rev * 10 + digit;
//             num = num / 10;

//         }
//         return rev;
//     }
//     public static void main(String args[]) {

//         int num = 123;
//         int ans = reverseNum(num);
//         System.out.println(ans);
//     }
// }

// public class Math {

//     public static int countNum(int num){

//         int count = 0;
//         while(num != 0){
//             int digit = num % 10;
//             count++;
//             num = num / 10;

//         }
//         return count;
//     }
//     public static void main(String args[]) {

//         int num = 123;
//         int ans = countNum(num);
//         System.out.println(ans);
//     }
// }

// // isPalidrom (Number)
// public class Math {

//     public static int reverseNum(int num) {

//         int rev = 0;
//         while (num != 0) {
//             int digit = num % 10;
//             rev = rev * 10 + digit;
//             num = num / 10;

//         }
//         return rev;
//     }

//     public static boolean  isPalindrom(int num) {

//         if (reverseNum(num) == num) {
//             return true;
//         }
//         else{
//             return false;
//         }

//     }

//     public static void main(String args[]) {

//         int num = 121;
//         if(isPalindrom(num)){
//             System.out.println("The number is Plaindrom");
//         }
//         else{
//             System.out.println("The number is not a Plaindrom");
//         }
//     }
// }

// isPalidrom (string)
// public class Math {

//     public static String reverseString(String str) {

//         String rev = "";
//         for (int i = str.length() - 1; i >= 0; i--) {
//             rev = rev + str.charAt(i);
//         }
//         return rev;
//     }

//     public static boolean isPalindrom(String str) {

//         if (reverseString(str).equals(str)) {
//             return true;
//         } else {
//             return false;
//         }

//     }

//     public static void main(String args[]) {

//         String str = "ABAs";
//         if (isPalindrom(str)) {
//             System.out.println("The String is Palindrom");
//         } else {
//             System.out.println("The String is not a Palindrom");
//         }
//     }
// }

// isPrime  TC : O(n)
// public class Math {

    
//     public static boolean isPrime(int n) {
//             if (n <= 1) {
//                 return false;
//             }

//         for (int i = 2; i * i <= n; i++){
//         // for (int i = 2; i < n; i++) {

//             // Negative numbers, 0 and 1 are not prime.

//             if (n % i == 0) {
//                 return false;

//             }
//         }

//         return true;

//     }

//     public static void main(String args[]) {
//         int num = 2;
//         if (isPrime(num)) {
//             System.out.println("The number is prime");
//         } else {
//             System.out.println("The number is not a prime");
//         }
//     }
// }

// // GCD
// class Math{

//     public static int gcd(int a, int b){
//         // int smallNum = (a < b )? a  : b;
//         // int bigNum = Integer.MIN_VALUE;
//         // for(int i = 1 ; i <= smallNum; i++){
//         //     if(a % i == 0 && b % i == 0){
//         //         if(i > bigNum ){
//         //             bigNum = i;
//         //         }
//         //     }
//         // }
//         // return bigNum;

//         // Euclidean Algorithm (Optimized Approach)
//         while (b != 0) {
//             int rem = a % b;
//             a = b;
//             b = rem;
//         }
//         return a;
//     }

//     public static void main(String args[]){
//         int a = 18;
//         int b = 12;

//         int ans = gcd(a,b);
//         System.out.println(ans);
//     }
// }

// LCM 
// class Math{

//     public static int gcd(int a, int b){

//         // Euclidean Algorithm (Optimized Approach)
//         while (b != 0) {
//             int rem = a % b;
//             a = b;
//             b = rem;
//         }
//         return a;
//     }
//     public static int lcm(int a, int b){

//         int lcm = (a * b)/ gcd(a, b);
//         return  lcm;
//     }

//     public static void main(String args[]){
//         int a = 18;
//         int b = 12;

//         int ans = lcm(a,b);
//         System.out.println(ans);
//     }
// }



// Armstring number      TC : O(log10(n))    SC : O(1) 
// class Math {

//     public static boolean armstringNum(int num) {

//         int sum = 0;
//         int orgNum = num;
//         while (num != 0) {
//             int digit = num % 10;
//             sum = sum + (digit * digit * digit);
//             num = num /10;
//         }
        
//         return orgNum == sum;
        
//     }

//     public static void main(String args[]) {
//         int num = 153;
//         if(armstringNum(num)){
//             System.out.println("The number is armstrong");
//         }
//         else{
//             System.out.println("The number is not armstrong");
//         }

//     }
// }

// Power of Number 
// Perfect number 
// Print All Prime from 1 to n

