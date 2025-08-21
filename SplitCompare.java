package week1;
 import java.util.*; 
public class SplitCompare { 
public static int findLength(String str) { 
int count = 0; 
try { 
for (;; count++) str.charAt(count); 
} catch (Exception e) {} 
return count; 
} 
public static String[] customSplit(String str) { 
int n = findLength(str); 
ArrayList<Integer> spaces = new ArrayList<>(); 
for (int i = 0; i < n; i++) if (str.charAt(i) == ' ') 
spaces.add(i); 
String[] words = new String[spaces.size() + 1]; 
int start = 0, idx = 0; 
for (int s : spaces) { 
words[idx++] = str.substring(start, s); 
start = s + 1; 
} 
words[idx] = str.substring(start); 
return words; 
} 
public static boolean compareArrays(String[] a, String[] b) { if (a.length != b.length) return false; 
for (int i = 0; i < a.length; i++) if (!a[i].equals(b[i])) return false;
return true; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter text: "); 
String input = sc.nextLine(); 
String[] custom = customSplit(input); 
String[] builtIn = input.split(" "); 
System.out.println("Equal: " + compareArrays(custom, builtIn)); sc.close(); 
} 
} 

