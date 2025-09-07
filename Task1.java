/* Author:	Tiffany Nguyen
 * Course:	CS 4732
 * Date:	July 7, 2021
 * Title:	Module 2, Project 1 - Task 1
 * 
 * Description:		This program will take a user's plaintext input, strip it of non-alphabetic characters, and convert it to all lower case characters.
 * 					Using the key provided by the user's input, the program will encrypt the paintext with the key using the vignere cipher and output
 * 					the cipher text. The program will then decrypt the cipher text using the key and output the result.
 */

import java.util.Scanner;

public class Task1
{
    static Scanner input = new Scanner(System.in);
    
    static String createKey(String plain, String key)
    {
        for (int i = 0; key.length() < plain.length(); i++)
        {
            key += key.charAt(i);
        }
        return key;
    }
    
    static String encrypt(String plain, String key)
    {
        String cipher = "";
        
        for (int i = 0; i < plain.length(); i++) {
        	int aNum = (int)'a';
        	int plainNum = (int)plain.charAt(i);
        	int keyNum = (int)key.charAt(i);
        	int cipherNum = (plainNum + keyNum) - aNum;
        	if (cipherNum > 122) {
        		cipherNum -= 26;
        	}
        	cipher += (char)cipherNum;
        }
        return cipher;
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
    
    public static void main(String[] args) {
        String plaintext = "";
        String key = "";
        String ciphertext = "";
        String decryptText = "";
        
        System.out.print("Please enter your plaintext string to encrypt: ");
        plaintext = input.nextLine();
        System.out.print("Please enter your key: ");
        key = input.nextLine();
        
        plaintext = plaintext.replaceAll("[^a-zA-Z]","");
        plaintext = plaintext.toLowerCase();
        key = key.replaceAll("[^a-zA-Z]","");
        key = key.toLowerCase();
        
        while (key.length() < 1) {
            System.out.print("Invalid key. Please enter a key containing at least one letter: ");
            key = input.nextLine();
            key = key.replaceAll("[^a-zA-Z]","");
            key = key.toLowerCase();
        }
        
        key = createKey(plaintext, key);
        ciphertext = encrypt(plaintext, key);
        
        System.out.println("Cipher text output: " + ciphertext);
        
        decryptText = decrypt(ciphertext, key);
        System.out.println("Decrypted text: " + decryptText);
    }
}