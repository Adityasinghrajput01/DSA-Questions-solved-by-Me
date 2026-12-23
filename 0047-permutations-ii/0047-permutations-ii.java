class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        boolean visited[] = new boolean[nums.length];
        backtrack(nums,new ArrayList<>(),ans,visited);
        return ans;
    }
    void backtrack(int nums[], List<Integer> temp,List<List<Integer>> ans,boolean[] visited){
        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i = 0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1] && !visited[i-1])
            continue;
            if(visited[i]) continue;
            visited[i] = true;
            temp.add(nums[i]);
            backtrack(nums,temp,ans,visited);
            temp.remove(temp.size()-1);
            visited[i] = false;
        }
    }
}