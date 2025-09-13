public class U2410178_L1_T5 {
    public static void main(String[] args) {
        // taking the numbers from arguments/args from the user
        // and converting them to integers from strings
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        // printing out the num1 to the power of num2 using built-in Math.pow
        System.out.println(Math.pow(num1, num2));
    }
}
