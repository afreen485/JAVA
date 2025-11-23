import java.util.StringTokenizer;

//javac -Xdiags:verbose StringMethods.java  
//dir *.java - gives all files name 

public class StringMethods 
{
    public static void main(String[] args) 
    {
        // Using String
        /*System.out.println("String Methods:");

        String str = "Hello, World!";
        System.out.println("Original String: " + str);
        System.out.println("Length: " + str.length());
        System.out.println("Character at index 7: " + str.charAt(7));
        System.out.println("Substring from index 7 to 12: " + str.substring(7, 12));
        System.out.println("Contains 'World': " + str.contains("World"));
        System.out.println("Starts with 'Hello': " + str.startsWith("Hello"));
        System.out.println("Ends with '!': " + str.endsWith("!"));
        System.out.println("Index of 'o': " + str.indexOf('o'));
        System.out.println("Last index of 'o': " + str.lastIndexOf('o'));
        System.out.println("Replace 'World' with 'Java': " + str.replace("World", "Java"));
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Trimmed String: " + str.trim());
        System.out.println("String equals 'Hello, World!': " + str.equals("Hello, World!"));
        System.out.println("String equalsIgnoreCase 'hello, world!': " + str.equalsIgnoreCase("hello, hi world!"));

       
        System.out.println("\nStringBuffer Methods:"); 

        StringBuffer s = new StringBuffer("HELLO"); //empty,string,number means capacity
        System.out.println("Original StringBuffer: " + s);
        System.out.println("Length: " + s.length());
        System.out.println("Capacity: " + s.capacity());
        s.append(", World!");
        System.out.println("After append: " + s);
        s.insert(5, " there");
        System.out.println("After insert: " + s);
        //s.replace(5, 9, " everyone");
        System.out.println("After replace: " + s.replace(5, 11, " everyone"));
        //s.delete(0, 6);
        System.out.println("After delete: " + s.delete(0, 5));
        s.reverse();
        System.out.println("After reverse: " + s);
        System.out.println("charAt(5): " + s.charAt(5));
        s.setCharAt(5, 'X');
        System.out.println("After setCharAt(5, 'X'): " + s);
        System.out.println("Substring (0, 5): " + s.substring(0, 5));
        System.out.println("After ensuring capacity (50): ");
        s.ensureCapacity(50);
        System.out.println("Capacity after ensuring: " + s.capacity());*/

        System.out.println("\nStringTokenizer Methods:");

        String sentence = "Java is a versatile programming language.";
        StringTokenizer st = new StringTokenizer(sentence, " ");
        System.out.println("Total tokens: " + st.countTokens());

        while (st.hasMoreTokens()) 
        {
            System.out.println(st.nextToken());
        }

        // Using StringTokenizer with different delimiters
        String complexSentence = "Java,is;amazing.";
        StringTokenizer st2 = new StringTokenizer(complexSentence, ",;.");
        System.out.println("\nTokens from complex sentence:");

        while (st2.hasMoreTokens()) 
        {
            System.out.println(st2.nextToken());
        }
    }
}