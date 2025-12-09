//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
  // to see how IntelliJ IDEA suggests fixing it.
    // Iterate through all numbers from 1 to 9999
    for (int i = 1; i <= 9999; i++) {
        // Check if the current number is an Armstrong number
        if (isArmstrongNumber(i)) {
            // Print the Armstrong number
            System.out.println(i);
        }
    }

}

// Method to check if a number is an Armstrong number
public static boolean isArmstrongNumber(int number) {
    int originalNumber = number; // Store the original number
    int sumOfCubes = 0; // Initialize the sum of the cubes of the digits

    // Loop to calculate the sum of the cubes of the digits
    while (number != 0) {
        int digit = number % 10; // Extract the last digit
        sumOfCubes += Math.pow(digit, 3); // Add the cube of the digit to the sum
        number /= 10; // Remove the last digit
    }

    // Check if the sum of the cubes equals the original number
    return sumOfCubes == originalNumber;
}
