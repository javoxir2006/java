import java.util.Scanner;

public class U2410178_L1_T1 {
    public static void main(String[] args) {
        // asking the number
        System.out.print("Enter a number to check: ");

        //getting the number
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        // used for determining the number prime
        boolean isPrime = true;

        // checking the base values 0 and 1 which is not prime
        if(num <= 1) {
            // and printing it
            System.out.println(num +" is not a prime number");
        }else {
            // then using for loop
            // we find the factor of the num
            for(int i = 2; i<num;i++){
                // if there is, assign isPrime to false
                if(num % i == 0){
                    isPrime = false;
                    // break the loop
                    break;
                }
            }


        }
        // using the isPrime, we print prime or no prime
        if(isPrime == true){
            System.out.println(num +" is a prime number");
        }else{
            System.out.println(num +" is not a prime number");
        }


        // we need to close input
        input.close();
    }
}