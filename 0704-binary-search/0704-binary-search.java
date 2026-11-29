class Solution {
    public int binary(int[] nums , int target , int low , int high)
    {
        if(low > high)
        {
            return -1;
        }
        int mid = low + (high-low)/2;;
        if(nums[mid]==target)
        {
            return mid;
        }
        else if(nums[mid]>target)
        {
            high = mid -1;
        }
        else{
            low = mid + 1;
        }
       return binary(nums,target,low,high);
    }
    public int search(int[] nums, int target) {
        int n=nums.length;
        int low=0;
        int high=n-1;
       int ans =  binary(nums ,target,low,high);
       return ans;
    //we are solving binary search using recursion 
        
    //     while(low<=high)
    //     {
    //         int mid = low + (high - low)/2;
    //         if(target==nums[mid])
    //         {
    //             return mid;
    //         }
    //         else if(target>nums[mid])
    //         {
    //             low = mid+1;
    //         }
    //         else{
    //             high = mid-1;
    //         }
    //     }
    //     return -1;
    // }
 }
}