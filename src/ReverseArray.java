import java.util.Arrays;
import java.util.Collections;
import java.util.stream.IntStream;

public class ReverseArray {


    public static void reverseArray(int[] arr){

        int left=0;
        int right=arr.length-1;


        while(left<right){

            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

    }

    //New Array that is reversed and returned
    static int[] reverseCopy(int[] arr){
        int[] reversedArr=new int[arr.length];
         for(int i=0;i<arr.length;i++){
             reversedArr[i]=arr[arr.length-1-i];
         }

         return reversedArr;
    }


    //Recursion method to reverse the array

    static void reverseRecursion(int[] arr,int left,int right){

        if(left>=right){


            return;
        }


        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;

        reverseRecursion(arr, left+1, right-1);
    }


    //Collections works with integer[] not int[] so we need to use Integer[] instead of int[]

    static void reverseUsingCollections(Integer[] arr){
        Collections.reverse(Arrays.asList(arr));
    }


    //Streams return a new array that is reversed and returned
    static int[] reverseWithStreams(int[] arr){

        return IntStream.range(0,arr.length)
                .map(i->arr[arr.length-1-i])
                .toArray();
     }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        reverseArray(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
