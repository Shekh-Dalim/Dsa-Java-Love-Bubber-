
public class StringVideo {
    
    public static void main(String args[]){

        // String firstname = "Ruhul";
        // firstname = "Dalim";
        // System.out.println(firstname == firstname);
        // System.out.println(firstname.equals(firstname));

        // String lastName = new String("Dalim");

        // System.out.println(firstname.length());
        // System.out.println(firstname.charAt(4));
        // System.out.println(lastName);

        // firstname = "Dalim";
        // System.out.println(firstname);


        // Scanner sc = new Scanner(System.in);
        // String str = sc.nextLine();
        // System.out.println(str);


        // String str = "Dalim";

        // // 1. length(): Returns the number of characters.
        // System.out.println(str.length()); // 5

        // // 2. charAt(): Returns the character at a specific index.
        // System.out.println(str.charAt(2)); // l

        // // 3. substring(): Extracts a portion of the String.
        // // beginIndex included, endIndex excluded.
        // System.out.println(str.substring(0, 3)); // Dal
        // System.out.println(str.substring(2));    // lim

        // // 4. contains(): Checks if a String contains a sequence.
        // System.out.println(str.contains("Dal")); // true

        // // 5. equals(): Compares String content (case-sensitive).
        // System.out.println(str.equals("Dalim")); // true
        // System.out.println(str.equals("dalim")); // false

        // // 6. equalsIgnoreCase(): Compares content ignoring case.
        // System.out.println(str.equalsIgnoreCase("dalim")); // true

        // // 7. toUpperCase(): Converts String to uppercase.
        // System.out.println(str.toUpperCase()); // DALIM

        // // 8. toLowerCase(): Converts String to lowercase.
        // System.out.println(str.toLowerCase()); // dalim

        // // 9. trim(): Removes leading and trailing spaces.
        // String name = "   Dalim   ";
        // System.out.println(name.trim()); // Dalim

        // // 10. split(): Splits a String into a String array.
        // String fullName = "Shekh Dalim";
        // String[] arr = fullName.split(" ");

        // for (String word : arr) {
        //     System.out.println(word); // Shekh, Dalim
        // }

        // // 11. startsWith(): Checks the starting characters.
        // System.out.println(str.startsWith("Da")); // true

        // // 12. endsWith(): Checks the ending characters.
        // System.out.println(str.endsWith("im")); // true

        // // 13. valueOf(): Converts another data type into String.
        // int num = 12345;
        // String stringNum = String.valueOf(num);
        // System.out.println(stringNum);          // 12345
        // System.out.println(stringNum.length()); // 5

        // // 14. toCharArray(): Converts String into a char array.
        // char[] ch = str.toCharArray();

        // for (char c : ch) {
        //     System.out.println(c); // D, a, l, i, m
        // }

        // // 15. isEmpty(): Checks whether String length is zero.
        // System.out.println("".isEmpty());    // true
        // System.out.println(" ".isEmpty());   // false
        // System.out.println(str.isEmpty());   // false

        // // 16. isBlank(): Checks if String is empty or whitespace.
        // System.out.println("".isBlank());    // true
        // System.out.println("   ".isBlank()); // true
        // System.out.println(str.isBlank());   // false

        // // 17. replace(): Replaces characters or character sequences.
        // System.out.println(str.replace('D', 'S')); // Salim
        // System.out.println(str.replace('a', 'o')); // Dolim
        // System.out.println(str.replace("Dal", "Sal")); // Salim



        // // Reverse a string 
        // String str = "Dalim";
        // for(int i = str.length()-1; i >= 0; i--){

        //     System.out.print(str.charAt(i) + " ");
        // }


        // Check String is a Palindrome or  not 
        String str = "MOM";
        String rev = "";
        for(int i = str.length()-1; i >= 0; i--){
            // System.out.print(str.charAt(i) + " ");
            rev = rev + str.charAt(i);
        }  

        if(rev.equals(str)){
            System.out.println("The number is Palindrome");
        }   
        else{
            System.out.println("The number is not Palindrome");
        } 


    }
}
