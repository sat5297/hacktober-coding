import java.util.Scanner;

class NumericStringToInt{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        String input = sc.next();

        try {
            //String value parsed to int
            int i = Integer.parseInt(input);
            System.out.format("Number %d was converted to int data type", i);
        }catch (NumberFormatException e){
            System.out.println("Invalid Input");
        }
    }
}
