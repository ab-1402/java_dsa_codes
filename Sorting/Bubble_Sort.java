public class Bubble_Sort{
    public static void main(String[] args) {
         int[] arr={40,79,3,5,7,8,45,67,32,4,0,-9,4,34,56,78,98,654,34567};
        int temp;
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }

            }

        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");

        }
        Bubble_Sort b=new Bubble_Sort();
        b.selectio_Sort(arr);
        


    }

     void selectio_Sort(int[] nums){

        for(int i=0;i<nums.length;i++){
            int index=i;
            for(int j=i+1;j<nums.length;j++){
                if(nums[j]>nums[index]){
                    index=j;
                }
            }
            int temp=nums[index];
            nums[index]=nums[i];
            nums[i]=temp;

        }

        System.out.println("");
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");

        }


    }
    
}