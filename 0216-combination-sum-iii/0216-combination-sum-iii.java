class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int nums[] = new int[9];
        for(int i = 0;i<9;i++){
            nums[i] = i+1;
        }
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),ans,k,n);
        return ans;
    }
    public void backtrack(int nums[],int start,List<Integer> temp,List<List<Integer>> ans,int k,int n){
        if(temp.size()==k && n==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(n<0){
            return;
        }
        for(int i =start;i<nums.length;i++){
            temp.add(nums[i]);
            backtrack(nums,i+1,temp,ans,k,n-nums[i]);
            temp.remove(temp.size()-1);
        }
    }
}