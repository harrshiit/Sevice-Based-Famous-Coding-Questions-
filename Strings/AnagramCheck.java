import java.util.*;
public class AnagramCheck {

    public static boolean isAnagram( String str1 , String str2){

        // Time: O(n log n) (because of sorting)
        // Space: O(n) (char arrays)

        str1=str1.toLowerCase(); // first change all in same case 
        str2=str2.toLowerCase();
       if(str1.length()!=str2.length()) return false ; // first check length even length not equals return false 
       char[] arr1 = str1.toCharArray(); // change the string into char  arrry
       char[] arr2 = str2.toCharArray();
       // now sort the words make palce at all their position 
       Arrays.sort(arr1);
       Arrays.sort(arr2); 

      return  Arrays.equals(arr1, arr2);

    }


    public static boolean isAnagramOptimal( String str1 , String str2){
        if( str1.length()!=str2.length()) return false ;
        str1.toLowerCase();
        str2.toLowerCase();
         // Create frequency array for 26 letters a-z
        int[] freq = new int[26]; // all initialized to 0
        // now update the frequnacy of words of both strings 
        for ( int i =0 ; i<str1.length() ; i++){
            // take any oflength either str1 or 2 both are equal  in length 
            int index1 = str1.charAt(i) - 'a';// subtarcting at chartracter ascii value with a ascii value
            // it  makes index starting with start with zero as subtracting ascii value of a ie 97
            freq[index1]++;// updating that index position by increasing 
            int index2 = str2.charAt(i)-'a';
            freq[index2]--;// upadte with subtracting thw index position if same words comes 
            // it first increases then subtract to become equivalent to zero  

            // check for count for ecah index for frequancy  array must be  zero 

            for ( int count : freq){
                if(count>0) return false;
            }
            return true ; 
        }

    }
    
}
