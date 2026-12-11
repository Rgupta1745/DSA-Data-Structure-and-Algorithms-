class Solution {
    public int removeElement(int[] nums, int val) {
        int x = 0;
        int y = 0;

        while(y < nums.length ){
            if( nums[y] != val){
                nums[x] = nums[y];
                x++;
            }
            y++;
        }
        return x;
    }
}