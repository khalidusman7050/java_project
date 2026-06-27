import java.util.Scanner;
public class Armostrong {
    public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("welcome the armostrong");
		System.out.print("please enter your number: ");
		int num = input.nextInt();
		boolean isArmstrong = isArmstrong(num);
		if (isArmstrong) {
			
			System.out.println("youre number is Armonstrong");
		}else {
			System.out.println("youre number is not Armonstrong");
		}
		
		
	}
	public static boolean isArmstrong(int num) {
		int digits = noOfDigits(num);
        int copyNum = num;
        int finalNumber = 0;
        while (num > 0){
            int lastDigit = num % 10;
            num /= 10;  
            finalNumber += pow( lastDigit, digits);         
        }
		return finalNumber == copyNum;
	}
    public static int pow(int num1, int num2){
        int result = num1;
        int  i = 1;
        while(i < num2) {
            result *= num1;
            i++;
        }


        return result;
    }



	public static int noOfDigits(int num) {
		int digits = 0;
		
		while (num > 0) {
			digits++;
			num /= 10;
		}
		
		return digits;
	}

}
