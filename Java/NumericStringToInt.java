class NumericStringToInt{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");

        int i = Integer.parseInt(sc.next());
        System.out.format("Number %d was converted to int data type", i);
    }
}
