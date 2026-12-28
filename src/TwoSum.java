import java.util.HashMap;
import java.util.Map;

public class TwoSum {


    public static int[] twoSum(int[] num,int target){

        Map<Integer,Integer> numsMap=new HashMap<>();


        int n=num.length;

        for(int i=0;i<n;i++){
            int complement=target-num[i];

            if(numsMap.containsKey(complement)){
                return new int[]{numsMap.get(complement),i};
            }

            numsMap.put(num[i],i);
        }


        return new int[]{-1,-1};
    }


    public static void main(String[] args) {

        int[] nums={2,7,11,15};
        int target=9;
        int[] result=twoSum(nums,target);
        System.out.println(result[0]+" "+result[1]);
    }

}
