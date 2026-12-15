class CountMonobitIntegers{
    public int countMonobit(int n) {
        int count=0;
        for(int i=0;i<=n;i++){
            String s=Integer.toBinaryString(i);
            if(s.equals("0")||s.matches("1+"))
            count++;
        }
        return count;
    }
}