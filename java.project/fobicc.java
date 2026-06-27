import java.util.Scanner;

public class fobicc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Fibonacci Series");
        System.out.print("Please enter your number: ");
        
        int num = input.nextInt();
        System.out.print("Here is the Fibonacci Series: ");
        printFibonacci(num);
        
        input.close();
    }

    public static void printFibonacci(int num) {
        if (num < 0) return;

        int first = 0, second = 1;

        System.out.print(first + " ");
        if (num == 0) return;

        System.out.print(second + " ");
        while (first + second <= num) {
            int third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third;
        }
    }
}

