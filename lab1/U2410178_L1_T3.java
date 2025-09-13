import java.util.Scanner;

public class U2410178_L1_T3 {
    public static void main(String[] args) {
        // asking for a number
        System.out.print("enter a number: ");
        
        // getting the number
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        // dividing num by 2 to check if it is even or odd
        // printing the corresponding messages
        if(num % 2 == 0) {
            System.out.println(num + " is even");
        }else{
            System.out.println(num + " is odd");
        }

        // closing the input
        input.close();
    }
}
