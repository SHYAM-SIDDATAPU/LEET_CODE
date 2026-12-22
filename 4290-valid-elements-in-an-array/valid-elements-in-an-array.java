class Solution {
    public List<Integer> findValidElements(int[] nums) {
        List<Integer> l=new ArrayList<>();
        Set<Integer> ind=new HashSet<>();
        ind.add(0);
        ind.add(nums.length-1);
        int lMin=nums[0];
        for(int i=1;i<nums.length-1;i++)
            if(lMin<nums[i]){
              ind.add(i);
              lMin=nums[i];
            }
        int rMin=nums[nums.length-1];
        for(int i=nums.length-2;i>0;i--)
            if(rMin<nums[i]){
              ind.add(i);
              rMin=nums[i];
            }
        List<Integer> indl= new ArrayList<>(ind);
        Collections.sort(indl);
        for(int i:indl)
            l.add(nums[i]);
        return l;
    }
}