/* Author:	Tiffany Nguyen
 * Course:	CS 4732
 * Date:	July 7, 2021
 * Title:	Module 2, Project 1 - Task 2
 * 
 * Description:		This program will take a user's input for a cipher text encrypted using the vignere cipher, a substring that is known within the plaintext, 
 * 					and the maximum size of the key used to encrypt the text. The program will then perform a brute force attack on the cipher text, starting
 * 					with 1 letter. The program will prompt the user to continue before incrementing the number of characters used in the brute force attack.
 * 					The program will output all possible key combinations if the substring is found within the plaintext.
 */

import java.util.Scanner;

public class Task2
{
	static Scanner input = new Scanner(System.in);
    public static int lengthCheck = 1;
    public static boolean globalFound = false;
    
    static String createKey(String plain, String key)
    {
        for (int i = 0; key.length() < plain.length(); i++)
        {
            key += key.charAt(i);
        }
        return key;
    }
    
    static String decrypt(String cipher, String key)
    {
        String plain = "";
        
        for (int i = 0; i < cipher.length(); i++) {
            int aNum = (int)'a';
            int cipherNum = (int)cipher.charAt(i);
            int keyNum = (int)key.charAt(i);
            int plainNum = (cipherNum - keyNum) + aNum;
            if (plainNum < 97) {
                plainNum += 26;
            }
            plain += (char)plainNum;
        }
        return plain;
    }
    
    static void bruteForce(String cipher, String substring, int keyLength) {
        String keyValue = "";
        String key = "";
        String plaintext = "";
        String menu;
        boolean continueBruteForce = true;
        char alpha = 'a';
        
        do {
            boolean isFound = false;
            final int totalKeyCombos = (int)Math.pow(26, lengthCheck);
            StringBuilder strBuilder = new StringBuilder(lengthCheck);
            for (int i = 0; i < totalKeyCombos; i++) {
                strBuilder.setLength(0);
                for (int j = 0, i2 = i; j < lengthCheck; j++, i2 /= 26) {
                    strBuilder.insert(0, (char)(alpha + i2 % 26));
                    keyValue = strBuilder.toString();
                }
                key = createKey(cipher, keyValue);
                plaintext = decrypt(cipher, key);
                
                isFound = plaintext.contains(substring);
                if (isFound) {
                    System.out.println("Possible key found!		Key: " + keyValue + " | Message: " + plaintext);
                    globalFound = true;
                }
            }
            
            if (!globalFound) {
                System.out.println("No possible keys found containing \"" + substring + "\".");
            }
            
            System.out.print("\nContinue to brute force? [Y/N] ");
            menu = input.nextLine();
            switch(menu) {
                case "Y":
                    if (lengthCheck < keyLength) {
                        lengthCheck++;
                        System.out.println("Incrementing key search to " + lengthCheck + " characters long.");
                        continueBruteForce = true;
                        break;
                    }
                    else if (lengthCheck == keyLength) {
                        System.out.println("All possible combinations found.");
                        continueBruteForce = false;
                        break;
                    }
                case "y":
                    continueBruteForce = true;
                    if (lengthCheck < keyLength) {
                        lengthCheck++;
                        System.out.println("Incrementing key search to " + lengthCheck + " characters long.");
                        continueBruteForce = true;
                        break;
                    }
                    else if (lengthCheck == keyLength) {
                        System.out.println("All possible combinations found.");
                        continueBruteForce = false;
                        break;
                    }
                case "N":
                    continueBruteForce = false;
                    break;
                case "n":
                    continueBruteForce = false;
                    break;
                default:
                    System.out.println("Invalid input. Please enter a \"Y\" or a \"N\".");
                    System.out.print(": ");
                    menu = input.nextLine();
            }
            
        } while (continueBruteForce);
        
    }
    
    public static void main(String[] args) {
        String plaintext = "";
        String ciphertext = "";
        int keyLength = -1;
        
        System.out.print("Please enter your cipher text: ");
        ciphertext = input.nextLine();
        System.out.print("Please enter your plaintext substring: ");
        plaintext = input.nextLine();
        System.out.print("Please enter the key length (1 - 10): ");
        keyLength = Integer.parseInt(input.nextLine());
        
        ciphertext = ciphertext.replaceAll("[^a-zA-Z]","");
        ciphertext = ciphertext.toLowerCase();
        plaintext = plaintext.replaceAll("[^a-zA-Z]","");
        plaintext = plaintext.toLowerCase();

        System.out.println("\nPerforming key search of "+ lengthCheck + " character long.");
        bruteForce(ciphertext, plaintext, keyLength);
    }
}