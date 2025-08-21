package week1;
 import java.util.*; 
public class ShortestLongest { 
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
public static int[] findShortestLongest(String[][] table) { int minIdx = 0, maxIdx = 0; 
for (int i = 1; i < table.length; i++) { 
int len = Integer.parseInt(table[i][1]);
if (len < Integer.parseInt(table[minIdx][1])) minIdx = i; 
if (len > Integer.parseInt(table[maxIdx][1])) maxIdx = i; 
} 
return new int[]{minIdx, maxIdx}; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter text: "); 
String input = sc.nextLine(); 
String[] words = customSplit(input); 
String[][] table = wordsWithLengths(words); 
int[] res = findShortestLongest(table); 
System.out.println("Shortest: " + table[res[0]][0]); 
System.out.println("Longest: " + table[res[1]][0]); 
sc.close(); 
} 
} 

