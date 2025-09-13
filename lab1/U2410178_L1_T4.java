import java.util.Scanner;

public class U2410178_L1_T4 {
    public static void main(String[] args) {
        // getting the number by the user
        System.out.print("enter number: ");

        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        // initializing the variable to store the result
        int factorial = 1;

        // using the for loop
        // multiplying the factorial by every number less than num
        for(int i = 1; i<=num; i++){
            factorial *= i;
        }

        // printing the result
        System.out.println("factorial of the number is " + factorial);

        input.close();
    }
    
}
