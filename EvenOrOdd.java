import java.util.*;

public class EvenOrOdd {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number ");
        int num = sc.nextInt();

        int check = num % 2;

        if(check == 0){
            System.out.print("The number is Even");
        }else{
            System.out.print("The number is Odd");
        }

        sc.close();
    }
}
