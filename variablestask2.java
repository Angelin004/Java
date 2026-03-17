import java.util.Scanner;

class variablestask2 {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Hello, enter your name: "); 
        String name = scan.nextLine(); 

        System.out.print("Enter your age: ");
        int age = scan.nextInt();

        System.out.print("Enter your place: ");
        String place = scan.nextLine();

        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
        System.out.println("My place is " + place);
        
        scan.close();
}
    
}
