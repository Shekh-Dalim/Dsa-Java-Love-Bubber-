public class Main {

    public static void main(String args[]) {

        int num = 5;
        for (int i = 0; i < 32; i++) {
            num = num << 1;  // Left sift 
            System.out.println(num);
            System.out.println();
        }
    }
}
