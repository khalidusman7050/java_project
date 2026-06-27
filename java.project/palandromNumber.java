import java.util.Scanner;

public class palandromNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome the palandrom number");
        System.out.print("please enter your number: ");
        int num = input.nextInt();
        boolean isPalandrom = ispalandrom(num);
       
        if (isPalandrom) {
            System.out.println("youre number is palandrom");
        }else {
            System.out.println("youre number is not palandrom");
        }
    }
    public static boolean ispalandrom(int num){
       int reversed = reverse(num);
        return num == reversed;
    }
    public static int reverse(int num){
        int newNumber = 0;
        while(num > 0){
            int digit = num % 10;
            newNumber = newNumber * 10 + digit;
            num /= 10;
        }
        return newNumber;
    }

}
