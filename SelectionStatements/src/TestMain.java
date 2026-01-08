import java.util.Scanner;

public class TestMain {
    public static void main(String[] args){
        SelectionBasics obj1=new SelectionBasics();
        System.out.println("Enter a Number");
        Scanner num=new Scanner(System.in);
        int i=num.nextInt();
        obj1.method1(i);

    }
}
