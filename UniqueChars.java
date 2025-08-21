package week1;
import java.util.Scanner; 
public class UniqueChars { 
public static int findLength(String str) { 
int count = 0; 
try { for (;; count++) str.charAt(count); } catch (Exception e) {} return count; 
} 
public static char[] uniqueCharacters(String str) { 
int n = findLength(str); 
char[] temp = new char[n]; 
int size = 0; 
for (int i = 0; i < n; i++) { 
char c = str.charAt(i); 
boolean unique = true; 
for (int j = 0; j < i; j++) if (str.charAt(j) == c) unique = false; 
if (unique) temp[size++] = c; 
} 
char[] result = new char[size]; 
for (int i = 0; i < size; i++) result[i] = temp[i]; 
return result; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter text: ");
String input = sc.nextLine(); 
char[] res = uniqueCharacters(input); 
System.out.print("Unique Characters: "); 
for (char c : res) System.out.print(c + " "); 
sc.close(); 
} 
} 

 