import java.util.*;
import java.time.Year; 
public class LeapYear {
// logic works here normal all  leap year divisible by 4 except centuryyears ( those year ending with 00)
//for century year it should be divisuble by 400  then it will be leap year 
    public static boolean isLeapYear( int year ){
        // Time Complexity: O(1) → constant time (only few arithmetic checks)
        //  Space Complexity: O(1) → no extra space used
        if(year%400==0) return true;// first chk for 400 if its is not divisivle not leap year 
        if(year%100==0) return false ;// if not disible by 400  check for century year 
        // if divisible by 100 must be century year and already not divible by 400 so it must return false
        if(year%4==0) return true;

        return false ; // if none of the condition satisfies 

        // also  use return (year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0));
    }
    

    public static boolean isLeapYearInbuilt( int year){
        // Java has a built-in way to check leap years using 
        // the java.time package
        return Year.isLeap(year);

    }
}