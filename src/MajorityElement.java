public class MajorityElement {

    static int majorityElement(int[] arr){


        int candidate=0;
        int count=0;

        for(int num:arr){

            if(count==0){
                candidate=num;
            }

            if(num==candidate){
                count++;
            }else{
                count--;
            }
        }

        return candidate;
    }

    public static void main(String[] args) {

        int[] arr = {3, 2, 3};

        int result = majorityElement(arr);
        System.out.println("The majority element is: " + result);
    }
}
