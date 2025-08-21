package week1;
 import java.util.Scanner; 
public class StringLength { 
public static int findLength(String str) { 
int count = 0; 
try { 
for (;; count++) { 
str.charAt(count); 
} 
} catch (Exception e) { 
} 
return count; 
} 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter a string: "); 
String input = sc.next(); 
System.out.println("Length (custom): " + findLength(input)); System.out.println("Length (built-in): " + input.length()); sc.close(); 
} 
}
