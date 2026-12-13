class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int candidate1=0;
        int candidate2=0;
        int count1=0;
        int count2=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==candidate1){
                count1++;
            }
            else if(nums[i]==candidate2){
                count2++;
            }
            else if(count1==0){
                candidate1=nums[i];
                count1++;
            }
            else if(count2==0){
                candidate2=nums[i];
                count2++;
            }
            else{
                count1--;
                count2--;
            }
            
        }
        int freq1=0;
        int freq2=0;
        for(int i=0;i<n;i++){
            if(nums[i]==candidate1){
                freq1++;
            }
            else if(nums[i]==candidate2){
                freq2++;
            }
            
        }
        List <Integer> result=new ArrayList<>();
        if(freq1>n/3){
            result.add(candidate1);

        }
        if(freq2>n/3){
            result.add(candidate2);

        }

    return result;    
    }
}