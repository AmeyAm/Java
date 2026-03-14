public class Variables {
    public static void main(String[] args) {
        
    
    //primitive = simple value stored directly in the memory (stack)
    //reference = memory address (stack) that points to the heap

    //primitive = int double char bool
    //reference = string array object

    //2 steps to create var = declaration, assignment


        int age = 20;
        int year = 2026;

        System.out.println(age);
        System.out.println(year);
        System.out.println("the year is " + year);

        double price = 1.25;

        System.out.println(price);

        char symbol = '@';

        System.out.println(symbol);

        boolean isstudent = true;

        System.out.println(isstudent);
        
        if(isstudent){
            System.out.println("you are a student");
        }
        else{
            System.out.println("you are not a student");
        }

        String name = "Amey";

        System.out.println("Hello " + name);



    }
}
