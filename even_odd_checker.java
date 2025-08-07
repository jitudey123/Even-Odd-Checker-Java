import java.util.Scanner;
public class even_odd_checker{
    public static void main(String[]args){
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter a number: ");
        int number = input.nextInt();
        
        if (number % 2 == 0){
            System.out.println("The Number is EVEN!");
        } else{
            System.out.println("The Number is ODD!");
        }

        input.close();
    }
}