import java.util.Scanner;

public class userinput {
    public static void main(String[] args) {
        
        Scanner scanner =new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.println("What is your GPA: ");
        double GPA = scanner.nextDouble();

        System.out.print("are you a student?: ");
        boolean isStudent = scanner.nextBoolean();
        

        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your GPA is: " + GPA);
        System.out.println("Student: " + isStudent);

        if(isStudent){
            System.out.println("you are enrolled");
        }
        else{
            System.out.println("you are not enrolled");
        }



        scanner.close();
    }
}
