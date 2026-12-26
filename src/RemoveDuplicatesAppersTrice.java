public class RemoveDuplicatesAppersTrice {



    static int removeDuplicate(int[] nums){

        if(nums==null||nums.length==0){
            return 0;
        }


        int k=2;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=nums[k-2]){
                nums[k]=nums[i];
                k++;
            }

        }
        return k;
    }

    public static void main(String[] args) {

        int[] nums={1,1,1,2,2,3};
        int k = removeDuplicate(nums);
        System.out.println("The length of the array after removing duplicates is: " + k);

        for(int i=0;i<k;i++){
            System.out.print(nums[i]+" ");
        }
    }
}
