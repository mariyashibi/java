import java.util.Scanner;

class enhancedstring {

    String str;

    void input() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        str = sc.nextLine();
    }

    // Reverse entire string
    void reverse() {

        String rev = "";

        for(int i = str.length() - 1; i >= 0; i--) {

            rev = rev + str.charAt(i);
        }

        System.out.println("Reversed string: " + rev);
    }

    // Reverse each word
    void reverseWord() {

        String[] words = str.split(" ");

        for(String w : words) {

            String rev = "";

            for(int i = w.length() - 1; i >= 0; i--) {

                rev = rev + w.charAt(i);
            }

            System.out.println("Reversed word: " + rev);
        }
    }

    // Count specific character
    void countCharacter() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter character to count: ");

        char ch = sc.next().charAt(0);

        int count = 0;

        for(int i = 0; i < str.length(); i++) {

            if(str.charAt(i) == ch) {

                count++;
            }
        }

        System.out.println("Character count: " + count);
    }

    // Convert to title case
    void titleCase() {

        String result = "";

        String[] words = str.split(" ");

        for(String w : words) {

            result = result +
                    w.toUpperCase().charAt(0) +
                    w.toLowerCase().substring(1) + " ";
        }

        System.out.println("Title case: " + result);
    }

    // Palindrome checking
    void palindrome() {

        String rev = "";

        for(int i = str.length() - 1; i >= 0; i--) {

            rev = rev + str.charAt(i);
        }

        if(str.equalsIgnoreCase(rev)) {

            System.out.println("String is palindrome");
        }

        else {

            System.out.println("String is not palindrome");
        }
    }

    // Count vowels and consonants
    void vowelConsonantCount() {

        int vowels = 0;
        int consonants = 0;

        str = str.toLowerCase();

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if(ch >= 'a' && ch <= 'z') {

                if(ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u') {

                    vowels++;
                }

                else {

                    consonants++;
                }
            }
        }

        System.out.println("Vowels count: " + vowels);
        System.out.println("Consonants count: " + consonants);
    }

    // Count words
    void wordCount() {

        String[] words = str.split(" ");

        System.out.println("Word count: " + words.length);
    }

    // Count each character
    void eachCharacterCount() {

       
    str = str.toLowerCase();

    char[] ch = str.toCharArray();

    for(int i = 0; i < ch.length; i++) {

        int count = 1;

        if(ch[i] == '0' || ch[i] == ' ')
            continue;

        for(int j = i + 1; j < ch.length; j++) {

            if(ch[i] == ch[j]) {

                count++;

                ch[j] = '0';
            }
        }

        System.out.println(ch[i] + " = " + count);
    }
}
                   
           
            
    }

    


