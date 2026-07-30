import java.util.Scanner;

class NumberStringProgram {

    // Palindrome Number
    void palindromeNumber(int num) {

        int original = num;
        int reverse = 0;

        while(num > 0) {

            int rem = num % 10;
            reverse = reverse * 10 + rem;
            num = num / 10;
        }

        if(original == reverse)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not Palindrome Number");
    }

    // Palindrome String
    void palindromeString(String str) {

        String reverse = "";

        for(int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        if(str.equals(reverse))
            System.out.println("Palindrome String");
        else
            System.out.println("Not Palindrome String");
    }

    // Armstrong Number
    void armstrong(int num) {

        int original = num;
        int sum = 0;

        while(num > 0) {

            int rem = num % 10;
            sum = sum + (rem * rem * rem);
            num = num / 10;
        }

        if(original == sum)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }

    // Prime Number
    void prime(int num) {

        int count = 0;

        for(int i = 1; i <= num; i++) {

            if(num % i == 0)
                count++;
        }

        if(count == 2)
            System.out.println("Prime Number");
        else
            System.out.println("Not Prime Number");
    }

    // Vowels and Consonants Count
    void vowelConsonant(String str) {

        int vowels = 0, consonants = 0;

        str = str.toLowerCase();

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if(ch >= 'a' && ch <= 'z') {

                if(ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    // Lowercase to Uppercase
    void lowerToUpper(String str) {

        String upper = str.toUpperCase();

        System.out.println("Uppercase String: " + upper);
    }
}

public class MainClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        NumberStringProgram obj = new NumberStringProgram();

        System.out.println("\n1. Palindrome Number");
        System.out.println("2. Palindrome String");
        System.out.println("3. Armstrong Number");
        System.out.println("4. Prime Number");
        System.out.println("5. Vowels and Consonants Count");
        System.out.println("6. Lowercase to Uppercase");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch(choice) {

            case 1:

                System.out.print("Enter number: ");
                int num1 = sc.nextInt();

                obj.palindromeNumber(num1);

                break;

            case 2:

                sc.nextLine();

                System.out.print("Enter string: ");
                String str1 = sc.nextLine();

                obj.palindromeString(str1);

                break;

            case 3:

                System.out.print("Enter number: ");
                int num2 = sc.nextInt();

                obj.armstrong(num2);

                break;

            case 4:

                System.out.print("Enter number: ");
                int num3 = sc.nextInt();

                obj.prime(num3);

                break;

            case 5:

                sc.nextLine();

                System.out.print("Enter string: ");
                String str2 = sc.nextLine();

                obj.vowelConsonant(str2);

                break;

            case 6:

                sc.nextLine();

                System.out.print("Enter lowercase string: ");
                String str3 = sc.nextLine();

                obj.lowerToUpper(str3);

                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}