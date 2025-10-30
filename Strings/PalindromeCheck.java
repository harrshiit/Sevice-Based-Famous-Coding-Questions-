public class PalindromeCheck {

    public static boolean isPlaindrome( String str){
// time -  O(n2) n for loop and n for internal Java creates a new String object each time. 
//It copies all existing characters from reversed into the new String. Then adds the new character to the end.

// space = O(n) bacsue of new reversed variable 
        String reversed = "";// to store reverse string 
        for ( int i = str.length()-1 ; i>=0; i--){
            reversed = reversed+ str.charAt(i);
        }
        return reversed.equals(str);

    }

    public static boolean isPlaindromeStringBuilder( String str ){
        //StringBuilder is mutable → appending doesn’t create new objects.So total operations = O(n) only.
        // Time: O(n) → single reverse pass
        // Space: O(n) → new string for reversed
        StringBuilder sb = new StringBuilder( str );
        String reversed = sb.reverse().toString();
        return reversed.equals(str); 

    }

    public static boolean isPlaindromeTwoPointer(String str) {

        //time = O(n)
        //space =O(1) no extra space used here 


        int  left =0 ;
        int right  = str.length()-1;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)) return false ;
            left++;
            right--;
        }

        return true ;
        
    }
    
}
