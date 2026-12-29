import java.util.HashMap;
import java.util.Map;

public class FirstUniqueCharacterinaString {


    public static int firstUnqiueChar(String s){

        int[] count=new int[26];

        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
        }

        for(int i=0;i<s.length();i++){

            if(count[s.charAt(i)-'a']==1){
                return i;
            }
        }
        return -1;
    }

    public static int firstUnqiChar2(String s){


        Map<Character,Integer> freq=new HashMap<>();


        for(char c:s.toCharArray()){


            freq.put(c,freq.getOrDefault(c,0)+1);
        }

        for(int i=0;i<s.length();i++){
            if(freq.get(s.charAt(i))==1){
                return i;
            }
        }
    return -1;
    }
    public static void main(String[] args) {

        String[] testCases={"leetcode","loveleetcode","aabbcc"};
        for(String s : testCases){
            int index = firstUnqiueChar(s);
            if(index != -1) {
                System.out.println("First unique character in \"" + s + "\" is at index: " + index);
            } else {
                System.out.println("No unique character found in \"" + s + "\".");
            }
        }

        for(String s : testCases){
            int index = firstUnqiChar2(s);
            if(index != -1) {
                System.out.println("First unique character in \"" + s + "\" using method 2 is at index: " + index);
            } else {
                System.out.println("No unique character found in \"" + s + "\" using method 2.");
            }
        }
    }
}
