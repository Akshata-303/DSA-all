//Merge two sorted arrays using extra space
//timme: o(m+n)
//spacs:  o(m+n)


class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] arr3 = new int[m+n];
        int left=0;
        int right=0;
        int index=0;
        while(left<m && right < n){
            if(nums1[left] <= nums2[right]){
                arr3[index]=nums1[left];
                index++;
                left++;
            }
            else{
               arr3[index]=nums2[right];
                index++;
                right++; 
            }

        }

        while(left<m){
            arr3[index++]=nums1[left++];
        }
        while(right<n){
            arr3[index++]=nums2[right++];
        }
        
        //when you need two sorted arrays back in both nums1 and nums2
        
        /*for(int i=0;i<m+n;i++){
            if(i<m){
                nums1[i]=arr3[i];
            }
            else{
                nums2[i-m]=arr3[i];
            }
            
        }*/

        for(int i=0;i<m+n;i++){
            nums1[i]=arr3[i];
        }

        return;
    }
}
