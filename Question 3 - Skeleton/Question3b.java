/**
 * Question 3b - Debug
 * The program allows users to input words and stores them in an ArrayList.
 * Users are prompted to enter words, and the program adds each word to the list until
 * the user enters "ZZZ" to quit. The current list is displayed after each input.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Question3b {
    public ArrayList<String> createList() {
        Scanner kb = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<String>();
        String word;
        /*final*/ String QUIT = "ZZZ";

        System.out.print("Enter a word to store or " + QUIT + " to quit >> ");
        word = kb.nextLine();

        while (!word.equals(QUIT)) {
            words.add(word);
            System.out.println("Current list: " + words);
            System.out.print("Enter a word to store or " + QUIT + " to quit >> ");
            word = kb.nextLine();
        }
        return words;
    }
}