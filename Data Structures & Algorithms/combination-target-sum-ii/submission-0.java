class Solution {
    List<List<Integer>> res; 
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res = new ArrayList<>();

        List<Integer> cur = new ArrayList<>() ; 
         Arrays.sort(candidates);

        backtrack (target , candidates , 0 , cur);
        return res ; 
        
    }

    private void backtrack (int target , int[]candidates , int i , List<Integer> cur)
    { 
        if(target == 0 ){
            res.add(new ArrayList(cur)) ; 
            return ; 
        }

        if(target < 0 || i >= candidates.length){
            return ; 
        }
        
        cur.add(candidates[i]);
        
        backtrack(target-candidates[i] ,  candidates , i+1 ,cur )  ;
        
        cur.remove(cur.size()-1) ; 
        
        while(i+1 < candidates.length && candidates[i] == candidates[i+1] ){i++;}

        backtrack(target ,  candidates , i+1,cur )  ;



    }
}
