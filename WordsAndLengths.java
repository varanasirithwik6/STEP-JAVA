package week1;

 import java.util.*; 
public class WordsAndLengths { 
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
public static String[][] wordsWithLengths(String[] words) { String[][] result = new String[words.length][2]; 
for (int i = 0; i < words.length; i++) { 
result[i][0] = words[i]; 
result[i][1] = String.valueOf(findLength(words[i])); 
} 
return result; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter text: "); 
String input = sc.nextLine(); 
String[] words = customSplit(input); 
String[][] table = wordsWithLengths(words); 
System.out.println("Word\tLength"); 
for (String[] row : table) { 
System.out.println(row[0] + "\t" + Integer.parseInt(row[1])); } 
sc.close(); 
} 
} 
