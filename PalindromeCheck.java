package week1;
import java.util.Scanner; 
public class PalindromeCheck { 
public static boolean logic1(String str) { 
int start = 0, end = str.length() - 1; 
while (start < end) { 
if (str.charAt(start) != str.charAt(end)) return false; start++; end--; 
} 
return true; 
} 
public static boolean logic2(String str, int start, int end) { if (start >= end) return true; 
if (str.charAt(start) != str.charAt(end)) return false; return logic2(str, start + 1, end - 1); 
}
public static boolean logic3(String str) { 
char[] arr = str.toCharArray(); 
char[] rev = new char[arr.length]; 
for (int i = 0; i < arr.length; i++) rev[i] = str.charAt(arr.length - 1 - i); 
for (int i = 0; i < arr.length; i++) if (arr[i] != rev[i]) return false; 
return true; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter text: "); 
String input = sc.nextLine(); 
System.out.println("Logic 1: " + logic1(input)); 
System.out.println("Logic 2: " + logic2(input, 0, input.length() - 1)); 
System.out.println("Logic 3: " + logic3(input)); 
sc.close(); 
} 
}