public class ValidAnagram {


    public static boolean isAnagram(String s,String t){

        if(s.length()!=t.length()){
            return false;
        }

        int[] arr=new int[26];


        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
            arr[t.charAt(i)-'a']--;
        }

        for(int count:arr){
            if(count!=0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String s="anagram";
        String t="nagaram";
        boolean result=isAnagram(s,t);
        System.out.println(result);
    }
}
