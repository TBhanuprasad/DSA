public class LongestCommonPrefix {


    public static String longestCommonPrefix(String[] strs){
        if(strs==null || strs.length==0)return "";


        String s1=strs[0];
        String s2=strs[strs.length-1];

         int idx=0;

         while(idx<s1.length()&& idx<s2.length()){
             if(s1.charAt(idx)==s2.charAt(idx)){
                 idx++;
             }else{
                 break;
             }
         }

         return s1.substring(0,idx);
    }

    public static void main(String[] args) {

        String[][] testCases = {
            {"flower", "flow", "flight"},
            {"dog", "racecar", "car"},
            {"interspecies", "interstellar", "interstate"},
            {"throne", "throne"},
            {"throne", "dungeon"}
        };

        for (String[] strs : testCases) {
            System.out.println("Longest common prefix for " + java.util.Arrays.toString(strs) + ": " + longestCommonPrefix(strs));
        }
    }
}
