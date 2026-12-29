class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>(); 
        List<Integer> subset = new ArrayList<>(); 
        backtrack(0, target, nums , subset);
        return res;
    }

    private void backtrack (int i , int target , int[]nums , List<Integer> cur)
    {
        if(target == 0){
            res.add(new ArrayList(cur)) ; 
            return ;  
        }

        if(target < 0 || i >= nums.length){return ; }

        cur.add(nums[i]);
        backtrack(i , target-nums[i] , nums , cur) ; 
        cur.remove(cur.size()-1); 
        backtrack(i +1, target , nums , cur) ; 


    }



}
