class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int mid=0;
        int low=0;
        int high=n-1;
        while(mid<=high){

            if(nums[mid]==2){
                int x=nums[mid];
                nums[mid]=nums[high];
                nums[high]=x;
                high--;
            }
            else if(nums[mid]==0){
                int temp=nums[mid];
                nums[mid]=nums[low];
                nums[low]=temp;
                low++;mid++;

            }
            else{
                mid++;
            }
        }
        
        
    }
}