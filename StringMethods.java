package week1;
import java.util.Scanner;
 public class StringMethods { 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.print("Enter full name: "); 
String fullName = scanner.nextLine(); 
System.out.print("Enter favorite programming language: "); String language = scanner.nextLine(); 
System.out.print("Enter a sentence about your programming experience: "); 

String sentence = scanner.nextLine(); 
String[] parts = fullName.split(" "); 
String firstName = parts[0];
String lastName = parts.length > 1 ? parts[1] : ""; 
int charCount = sentence.replace(" ", "").length(); 
String upperLang = language.toUpperCase(); 
System.out.println("Summary:"); 
System.out.println("First Name: " + firstName); 
System.out.println("Last Name: " + lastName); 
System.out.println("Language: " + upperLang); 
System.out.println("Characters (excluding spaces): " + charCount); 
scanner.close(); 
} 
} 
