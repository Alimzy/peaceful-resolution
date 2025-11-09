import java.util.Scanner;

public class Range{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number:");
        int number = input.nextInt();
        
        if(number >= 1 && number <= 100){
        System.out.println("YO! You are in range");
        }else{
        System.out.println("YO! You are out of range");
        }
}
}
