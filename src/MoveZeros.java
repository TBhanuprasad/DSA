public class MoveZeros {


    public static void moveZeros(int[] nums){

        int left=0;

        for(int right=0;right<nums.length;right++){
            if(nums[right]!=0){
                int temp=nums[left];
                nums[left]=nums[right];
                nums[right]=temp;
                left++;
            }
        }
    }

    public static void moveZeros2(int[] nums){

        int insertPos=0;

        for(int i=0;i<nums.length;i++){

            if(nums[i]!=0){
                nums[insertPos]=nums[i];
                insertPos++;
            }

        }

        while(insertPos<nums.length){
            nums[insertPos]=0;
            insertPos++;
        }
    }


    public static void moveZeros3Left(int[] nums){

        int right=nums.length-1;

        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]!=0){
                nums[right]=nums[i];
                right--;
            }
        }

        while(right>=0){
            nums[right]=0;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] testCase1 = {0, 1, 0, 3, 12};
        moveZeros(testCase1);
        System.out.print("After moving zeros: ");
        for (int num : testCase1) {
            System.out.print(num + " ");
        }
        System.out.println();
        moveZeros2(testCase1);
        System.out.print("After moving zeros with moveZeros2: ");
        for (int num : testCase1) {
            System.out.print(num + " ");
        }
        System.out.println();

        moveZeros3Left(testCase1);
        System.out.print("After moving zeros with moveZeros3: ");
        for (int num : testCase1) {

            System.out.print(num + " ");

        }
        System.out.println();

    }

}
