package week1;
import java.util.Scanner; 
public class CharFrequency { 
public static String[][] frequency(String str) { 
int[] freq = new int[256]; 
for (int i = 0; i < str.length(); i++) freq[str.charAt(i)]++; String[][] result = new String[str.length()][2]; 
int k = 0; 
for (int i = 0; i < str.length(); i++) { 
char c = str.charAt(i); 
if (freq[c] > 0) { 
result[k][0] = String.valueOf(c); 
result[k][1] = String.valueOf(freq[c]); 
freq[c] = 0; 
k++; 
} 
} 
String[][] trimmed = new String[k][2]; 
for (int i = 0; i < k; i++) trimmed[i] = result[i]; 
return trimmed; 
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

