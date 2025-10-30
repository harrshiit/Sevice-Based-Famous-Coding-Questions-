public class CompressString {
    
    // Compress a string such that consecutive repeated characters are represented 
    // by the character followed by its count.

    public static String Compress(String str ){
        StringBuilder compress = new StringBuilder();
        int count = 1 ; 
        for( int i =1  ;i <str.length(); i++){
            if(str.charAt(i)==str.charAt(i-1)){
                count ++;
            }
            else{
               compress.append(str.charAt(i-1));
               compress.append(count);
            }
        }
        // for last set of sentence
        compress.append(str.charAt(str.length()-1));
        compress.append(count);
        return compress.toString();
    }
}
