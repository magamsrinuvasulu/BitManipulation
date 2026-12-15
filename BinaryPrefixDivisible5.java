class BinaryPrefixDivisibleBy5{
    public List<Boolean> prefixesDivBy5(int[] nums) {
        ArrayList<Boolean> ans=new ArrayList<>();
        int rem=0;
        for(int num:nums){
            rem=(rem*2+num)%5;
            ans.add(rem==0);
        }
        return ans;
    }
}