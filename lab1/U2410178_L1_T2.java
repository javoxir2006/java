
public class U2410178_L1_T2 {
    public static void main(String[] args) {
        // three numbers given
        int num1 = 20;
        int num2 = 30;
        int num3 = 21;

        // for storing the largest one
        int largest;

        // if statement to compare first two nums
        if(num1 > num2) {
            // assigning the first number to largest
            largest = num1;
            // again using if statement to compare largest/num1 to num3
            if(largest < num3){
                // if so, making num3 the largest
                largest = num3;
            }
        }else{
            // this one also same as above, but with num2
            largest = num2;
            if(largest < num3){
                largest = num3;
            }
        }

        // printing the result
        System.out.println("Largest: " + largest);
        
    }
}
