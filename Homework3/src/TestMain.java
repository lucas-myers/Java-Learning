import java.util.Scanner;

public class TestMain {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        int [] arr1 = new int[6];
        System.out.println("Enter the values: ");
        for (int i=0; i < arr1.length; i++){
            arr1[i] = input.nextInt();
        }
        ZigZagPattern obj1 = new ZigZagPattern();
        boolean result = obj1.isZigZag(arr1);


        System.out.println("The list has a zig-zag pattern: " + result);

        input.close();
    }
}
