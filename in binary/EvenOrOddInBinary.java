import java.util.*;
public class EvenOrOddInBinary {
    public static void OddorEven(int a){
        if((a & 1)==0){
            System.out.print("Given number is Even");
        }else{
            System.out.print("Given number is Odd");
        }

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number ");
        int num = sc.nextInt();

        OddorEven(num);

        sc.close();
    }    
}
