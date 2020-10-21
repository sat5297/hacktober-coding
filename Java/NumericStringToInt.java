import java.util.Scanner;

class NumericStringToInt{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int i =0;

        try {
            i = Integer.parseInt(sc.next());
            System.out.format("Number %d was converted to int data type", i);
        }catch (NumberFormatException e){
            System.out.println("Invalid Input");
        }
    }
}
