public class Main {
    public static boolean isEven(int number){
        return number % 2 == 0;
    }

    // Method untuk ngecek sebuah grade
    // 85 => A
    // 75 => B`
    // 65 => C
    public static char checkGrade(int score){
        if(score < 0){
            throw new IllegalArgumentException("Score cannot be negative");
        }

        if(score >= 85){
            return 'A';
        }else if(score >= 75){
            return 'B';
        }else if(score >= 65){
            return 'C';
        }

        return 'D';
    } 

    public static void main(String[] args){

        // Variable declarations
        int age = 40;
        double height = 5.9;
        char initial = 'J';
        boolean isAdult = true;
        String name = "John Doe";
        

        // Operators
        // Arithmetic operators
        int sum = age + 10; // Addition
        double product = height * 2; // Multiplication
        int difference = age - 5; // Subtraction
        double quotient = height / 2; // Division
        int remainder = age % 3; // Modulus

        // Comparison operators
        boolean isOlder = age > 30; // Greater than
        boolean isYounger = age < 50; // Less than
        boolean isEqual = age == 40; // Equal to

        // logical operators
        boolean isAdultAndTall = isAdult && (height > 6); // Logical AND
        boolean isAdultOrTall = isAdult || (height > 6); // Logical OR
        boolean isNotAdult = !isAdult; // Logical NOT

        // Conditonal statements
        if (isAdult) {
            System.out.println(name + " is an adult.");
        } else {
            System.out.println(name + " is not an adult.");
        }

        // Switch statement
        boolean result = switch(age){
            case 18 -> true;
            case 21 -> true;
            case 40 -> true;
            default -> false;
        };

        switch(age){
            case 18:
                System.out.println(name + " is 18 years old.");
                break;
            case 21:
                System.out.println(name + " is 21 years old.");
                break;
            case 40:
                System.out.println(name + " is 40 years old.");
                break;
            default:
                System.out.println(name + "'s age is not specifically handled.");
        }


        // Loops
        // for loop
        for(int i = 0; i < 5; i++){
            System.out.println("Iteration: " + i);
        }

        int i = 0;
        while(i<5){
            System.out.println("While loop iteration: " + i);
            i++;
        }

        // Array
        String[] fruits = {"Apple", "Banana", "Cherry"};

        // For-each loop
        for(String fruit : fruits){
            System.out.println("Fruit: " + fruit);
        }

        // System.out.println(isEven(9));
        // System.out.println(isEven(3));

        System.out.println(checkGrade(-50));
    }
}