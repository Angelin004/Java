import java.util.Scanner; // 1. Add this import

class variablestask {
    public static void main(String args[]) {
        // 2. Initialize the Scanner object
        Scanner scan = new Scanner(System.in);

        System.out.print("Hello, enter your name: "); // Capital S
        String name = scan.nextLine(); // Capital L in nextLine

        System.out.print("Enter your age: ");
        int age = scan.nextInt();

        // 3. Use the variables you created instead of hardcoding strings
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
        
        scan.close(); // Good practice to close the scanner
    }
}