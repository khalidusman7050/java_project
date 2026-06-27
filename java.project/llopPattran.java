import java.util.Scanner;

public class llopPattran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome the pattran");
        System.out.print("please enter your number: ");
        int rows = input.nextInt();
        pattern(rows);
        System.out.println("\nhere is the reverse pattran");
         printReversePattern(rows);
         System.out.println("\nhere is the right angle pattran");
         printPattern(rows);

    }
    public static void printPattern(int maxRow){
        int rows = maxRow;
        while (rows > 0){
             // this loop for space
            int j = 0;
            while (j < rows - 1) {

                System.out.print("  ");
                j++;
                
            }


            // this row print starts
            int i = 0;
            while(i <= (maxRow - rows)){
                System.out.print("* ");
             i++;
            }
            System.out.println();
            rows--;

        
            
        }
    }



    public static void printReversePattern(int maxRow){
        int rows = maxRow;
        while (rows > 0){

           
            int i  = 0;
            while (i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }

    public static void pattern(int maxRow) {
        int rows  = 0;
        while (rows < maxRow) {
            System.out.print("* ");
            int i = 0;
            while(i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows++;
        }
    }
}
