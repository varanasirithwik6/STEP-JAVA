package week1;
 import java.util.Scanner; 
public class UniqueFrequency { 
public static char[] uniqueChars(String str) { 
int n = str.length(); 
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
public static String[][] frequency(String str) { 
char[] unique = uniqueChars(str); 
int[] freq = new int[256]; 
for (int i = 0; i < str.length(); i++) freq[str.charAt(i)]++; String[][] result = new String[unique.length][2]; 
for (int i = 0; i < unique.length; i++) { 
result[i][0] = String.valueOf(unique[i]); 
result[i][1] = String.valueOf(freq[unique[i]]); 
} 
return result; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in);
System.out.print("Enter text: "); 
String input = sc.nextLine(); 
String[][] res = frequency(input); 
for (String[] row : res) System.out.println(row[0] + " -> " + row[1]); 
sc.close(); 
} 
} 
