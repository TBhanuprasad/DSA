public class MergeSortedArray {

//    I used the Two Pointer technique to merge two sorted arrays. I initialized three pointers,
//    i and j at the last valid elements of both arrays, and k at the last available position in nums1. I compare elements from right to left and place the larger element at position k.
//    This avoids overwriting existing elements in nums1.
//        I continue until all elements of nums2 are merged.
//    The time complexity is O(m+n), and the auxiliary space complexity is O(1)
    public static void mergeSortedArray(int[] nums1,int m,int[] nums2,int n){

        int i=m-1;
        int j=n-1;
        int k=m+n-1;


        while(j>=0){
            if(i>=0&& nums1[i]>nums2[j]){
                nums1[k--]=nums1[i--];
            }
            else{
                nums1[k--]=nums2[j--];
            }
        }



    }



    public static void main(String[] args) {

        int[] nums1 = {1,2,3,0,0,0};
        int [] nums2 = {2,5,6};
        int n = 3;
        int m=3;
        mergeSortedArray(nums1,m, nums2,n);

        for(int i=0;i<nums1.length;i++){
            System.out.print(nums1[i]+" ");
        }
    }
}
