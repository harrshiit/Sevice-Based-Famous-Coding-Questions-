import java.util.*;
public class togglecase {
    //program that reads a line of text from the user and prints each word on a new line after toggling the
    // case of every character (uppercase → lowercase, lowercase → uppercase).
    public static void convertandPrint( String str){
        String words [] = str.split(" ");
       // This line takes a sentence (the string str) and cuts it into small pieces (words) wherever it finds a space (" ").
       // Each word is stored inside an array called words.
       for( String word : words ){
        // looping to each word word[0] word[1] ....
        StringBuilder converted = new StringBuilder(); 
        // to store new converted words 
        for( int i =0 ; i<word.length();i++){
            char ch = word.charAt(i);
            if(Character.isUpperCase(ch)) converted.append(Character.toLowerCase(ch));
            else if( Character.isLowerCase(ch)) converted.append(Character.toUpperCase(ch));
            else converted.append(ch);
        }
        System.out.println(converted.toString());
       }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the  sentence :");
        String input = sc.nextLine();
        convertandPrint(input);
        sc.close();
        
    }
    
}
