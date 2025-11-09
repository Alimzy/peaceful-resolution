import java.util.Scanner;

public class Password{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String username = "Alimzy";
        int password = 272727;

        System.out.println("Enter Username:");
        String alimzyUsername = input.nextLine();

        System.out.println("Enter password:");
        int alimzyPassword = input.nextInt();

        if(alimzyUsername.equals(username) && alimzyPassword == password){
        System.out.println("Login Succesful!");
        }else{
        System.out.println("Login Failed!");
        }
        
}
}

