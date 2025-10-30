import java.util.*;
public class RemoveDuplicate {

//     Given a string s which may contain lowercase and uppercase characters,
// The task is to remove all duplicate characters from the string and return the resultant string.

    public static String removeduplicates( String str){
        StringBuilder result = new StringBuilder();// used to buid final output string 
        HashSet<Character> seen  =new HashSet<>();// to keep track of already seen character 
        for( int i =0 ; i<str.length();i++){
            char currentChracter = str.charAt(i);
            if(!seen.contains(currentChracter)){
            seen.add(currentChracter);
            // here now we have to append  it in the resultant string 
            // as we dont directly print  the hashmap stored items here because hashmap doesnot contains the order
             result.append(currentChracter);
            }
        }

        return result.toString();
    }
    
}
