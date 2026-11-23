package week10;
import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int x = 0;
        System.out.print("Enter a new number: ");
        x = input.nextInt();
        if (x%2 == 0){
            System.out.println(x + " Is an even number. ");
        }else{
            System.out.println(x + " Is an odd number. ");
        }
        input.close();
        }
    }
    
