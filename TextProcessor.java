package week1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
 public class TextProcessor { 
public static String cleanInput(String input) { 
String trimmed = input.trim().replaceAll("\\s+", " "); 
return Character.toUpperCase(trimmed.charAt(0)) + 
trimmed.substring(1).toLowerCase(); 
} 
public static void analyzeText(String text) { 
String[] words = text.split("\\s+"); 
int wordCount = words.length;
int charCount = text.replace(" ", "").length(); 
int sentenceCount = text.split("[.!?]").length; 
String longestWord = ""; 
Map<Character, Integer> freq = new HashMap<>(); 
for (String w : words) { 
if (w.length() > longestWord.length()) longestWord = w; for (char c : w.toCharArray()) { 
freq.put(c, freq.getOrDefault(c, 0) + 1); 
} 
} 
char mostCommon = ' '; 
int maxFreq = 0; 
for (Map.Entry<Character, Integer> entry : freq.entrySet()) { if (entry.getValue() > maxFreq) { 
maxFreq = entry.getValue(); 
mostCommon = entry.getKey(); 
} 
} 
System.out.println("Words: " + wordCount); 
System.out.println("Sentences: " + sentenceCount); 
System.out.println("Characters (no spaces): " + charCount); System.out.println("Longest Word: " + longestWord); 
System.out.println("Most Common Character: " + mostCommon); } 
public static String[] getWordsSorted(String text) { String cleaned = text.replaceAll("[^a-zA-Z ]", ""); 
String[] words = cleaned.split("\\s+"); 
Arrays.sort(words, String.CASE_INSENSITIVE_ORDER); 
return words; 
} 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.println("=== TEXT PROCESSOR ==="); 
System.out.print("Enter a paragraph: "); 
String paragraph = scanner.nextLine(); 
String cleaned = cleanInput(paragraph); 
analyzeText(cleaned); 
String[] sortedWords = getWordsSorted(cleaned); 
System.out.println("Sorted Words: " + 
Arrays.toString(sortedWords));
System.out.print("Search for a word: "); 
String search = scanner.nextLine(); 
boolean found = Arrays.asList(sortedWords).contains(search); System.out.println("Found: " + found); 
scanner.close(); 
} 
}
