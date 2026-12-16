import java.util.Scanner;

class task2 {

    
    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0, reverse = 0, count = 0;
        int armstrongSum = 0;

       
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        
        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + digit;

            reverse = reverse * 10 + digit;

            armstrongSum += (int) Math.pow(digit, count);

            temp = temp / 10;
        }

        
        boolean palindrome = (num == reverse);

        
        boolean armstrong = (num == armstrongSum);

        
        boolean prime = true;

        if (num <= 1) {
            prime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        
        int fact = factorial(sum);
        System.out.println("\n===== NUMBER ANALYSIS =====");

        System.out.println("Original Number: " + num);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);

        System.out.println("Palindrome: " +
                (palindrome ? "Yes" : "No"));

        System.out.println("Armstrong: " +
                (armstrong ? "Yes" : "No"));

        System.out.println("Prime: " +
                (prime ? "Yes" : "No"));

        System.out.println("Factorial of Digit Sum: " + fact);

        sc.close();
    }
}