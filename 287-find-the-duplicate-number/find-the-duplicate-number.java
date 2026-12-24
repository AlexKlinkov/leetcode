class Solution {
    public int findDuplicate(int[] nums) {
        // We find the meeting place of the turtle and the hare.
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];           // step 1
            fast = nums[nums[fast]];     // step 2
        } while (slow != fast);

        // We find the entry point to the loop (this is the duplicate).
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        
        return slow;
    }
}