//optimal solution for NextPermuation problem 

class NextPermuation {
   public void reverseArr(int[] nums,int i,int j){
    
    while(i<j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
        i++;
        j--;
    }
   }

    public void nextPermutation(int[] nums) {
        // Your code goes here
        int n=nums.length;
        int index= -1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                index=i;
                break;
            }
        }

        if(index==-1){
         reverseArr(nums,0,n-1);
          return;   
        }

        
        for(int i=n-1;i>index;i--){
            if(nums[i]>nums[index]){
                int temp=nums[i];
                nums[i]=nums[index];
                nums[index]=temp;
                break;
            }
        }

        reverseArr(nums,index+1,n-1);
        return;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        new NextPermuation().nextPermutation(nums);
        System.out.println(java.util.Arrays.toString(nums));
    }
  }
