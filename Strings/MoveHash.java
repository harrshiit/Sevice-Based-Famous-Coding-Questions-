public class MoveHash {
    //Write a function to accept a string and move all '#' characters to the front 
    //while keeping the other characters in their relative positions.

    public static String MoveHashfxn( String str ){
        StringBuilder letter =new StringBuilder();
        int hashcount = 0 ;
        for(int i=0 ; i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='#') hashcount++;
            else letter.append(ch);
            StringBuilder result = new StringBuilder();
            for( int j=0 ; i<hashcount ;j++){
                result.append('#');
            }
            result.append(letter);
            return result.toString();

        }

    }

    
}
