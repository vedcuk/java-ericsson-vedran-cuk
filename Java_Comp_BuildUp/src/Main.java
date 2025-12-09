//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);

    // Define and validate the configurable limit
    System.out.print("Enter the upper limit (must be greater than 0): ");
    int limit = scanner.nextInt();

    if (limit < 1) {
        System.out.println("Limit mora biti veći od 0!");
        return; // Exit the program
    }

    // Output the formatted results
    System.out.printf("Armstrong numbers between 1 and %d are:%n", limit);

    // Iterate through numbers to find and print Armstrong numbers
    for (int i = 1; i <= limit; i++) {
        if (isArmstrong(i)) {
            System.out.println(i);
        }
    }

    scanner.close(); // Close the scanner to release resources


}

public static boolean isArmstrong(int number) {
    int originalNumber = number;
    int sumOfCubes = 0;

    // Loop to calculate the sum of the cubes of the digits
    while (number != 0) {
        int digit = number % 10; // Extract the last digit
        sumOfCubes += Math.pow(digit, 3); // Add the cube of the digit
        number /= 10; // Remove the last digit
    }

    // Return true if the sum of cubes equals the original number
    return sumOfCubes == originalNumber;
}
