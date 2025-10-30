import java.util.*;
public class LeftandRightRotateArray {

    // for left rotate the array by k plces 

    public static void LeftRotate( int[] arr , int k){
        //  1.first rotate k elements from starting 
        //2. rotate rest elements 
        //3. rotate entire  array 
        int n = arr.length;
        k= k%n;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr , 0, n-1);
      }

      public static void RightRotate( int[] arr , int k){
//  1️⃣ Reverse last k elements
// 2️⃣ Reverse first (n - k) elements or reverse remaining 
// 3️⃣ Reverse the entire array
  int n = arr.length;
  k= k%n;
  reverse(arr , n-k ,n-1); // last k elements 
  reverse(arr, 0 , n-k-1); // remaining firts n-k elements 
  reverse( arr , 0 ,n-1);
      }

      public static void reverse(int [] arr , int start , int end ){
        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]= temp;
            start++;
            end--;
        }
      }

      public static void main(String[] args) {
        System.out.println(" enter the no of elements for array");
        Scanner sc = new Scanner(System.in);
       int  n = sc.nextInt();
       int [] arr = new int[n];
       System.out.println(" enter the element of array ");
       for( int i =0 ; i<n;i++){
        arr[i]=sc.nextInt();
         }
         System.out.println("enter the no of palces want to rotate the element ");
         int k = sc.nextInt();
         System.out.println("now tell what you want left or right rotae the array ");
         System.out.println(" press LR for left rotate or RR for right rotate ");
         String choice= sc.next();
         if(choice.equalsIgnoreCase("LR"))
         LeftRotate( arr , k);
         else if (choice.equalsIgnoreCase("RR"))
         RightRotate(arr ,k);
         else  
         System.out.println(" invalid input");
         System.out.println(Arrays.toString(arr));// print array without loop 

         
        
      }
    
}
