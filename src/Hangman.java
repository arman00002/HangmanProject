import java.util.*;

public class Hangman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] words = {"apple", "banana", "computer", "java", "hangman"};
        String word = words[new Random().nextInt(words.length)];

        char[] guess = new char[word.length()];
        Arrays.fill(guess, '_');

        int attempts = 6;

        while (attempts > 0) {
            System.out.println("Word: " + String.valueOf(guess));
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter a letter: ");

            char ch = sc.next().toLowerCase().charAt(0);

            boolean correct = false;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == ch && guess[i] == '_') {
                    guess[i] = ch;
                    correct = true;
                }
            }

            if (!correct) {
                attempts--;
                System.out.println("Wrong guess!");
            }

            if (String.valueOf(guess).equals(word)) {
                System.out.println("Congratulations! You guessed the word: " + word);
                return;
            }
        }

        System.out.println("You lost! The word was: " + word);
    }
}
