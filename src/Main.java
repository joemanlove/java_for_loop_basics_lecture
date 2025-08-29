public class Main {
    public static void main(String[] args) {
        System.out.println("For Loop Basics");

        // initialize, condition, increment outer loop, use i as this variable
        for (int i = 0; i < 10; i+=2){
            System.out.printf("The loop counter is: %d%n", i);
            // initialize, condition, increment inner loop, use j as this variable
            for (int j = 0; j < 2; j++){
                System.out.printf("The inner loop counter is: %d%n", j);
                // a third loop would use k as a variable

            }
        }

        // later on
        // enhanced for loops
        // while loops
        // do-while loops

    }
}