import java.util.Scanner;

public class Temperature{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter Temperature:");
        double patient = input.nextDouble();

        if(patient < 15){
        System.out.println("Cold");
        }else if(patient >= 15 && patient < 30){
        System.out.println("warm");
        }else{
        System.out.println("Hot");      
        }
        

}
}
