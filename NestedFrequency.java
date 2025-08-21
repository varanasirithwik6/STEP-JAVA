package week1;
import java.util.Scanner; 
public class NestedFrequency { 
public static String[] frequency(String str) { 
char[] arr = str.toCharArray(); 
int[] freq = new int[arr.length]; 
for (int i = 0; i < arr.length; i++) { 
if (arr[i] == '0') continue; 
freq[i] = 1; 
for (int j = i + 1; j < arr.length; j++) { 
if (arr[i] == arr[j]) { 
freq[i]++; 
arr[j] = '0'; 
} 
} 
} 
String[] result = new String[arr.length]; 
int k = 0; 
for (int i = 0; i < arr.length; i++) { 
if (arr[i] != '0') result[k++] = arr[i] + " -> " + freq[i]; } 
String[] trimmed = new String[k]; 
for (int i = 0; i < k; i++) trimmed[i] = result[i]; 
return trimmed; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter text: "); 
String input = sc.nextLine(); 
String[] res = frequency(input); 
for (String r : res) System.out.println(r); 
sc.close(); 
} 
}

 