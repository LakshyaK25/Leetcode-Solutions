class Solution {
    public int findMirrorException(int[] nums) {
       //God is Great
       HashSet<Integer> set = new HashSet<>();
       for(int i : nums){
        set.add(i);
       }
       for(int i : nums){
        int re = rev(i);
        if(!set.contains(re)) return i;
       }
       return -1;    
    }
    private int rev(int x){
        int ans = 0;
        while( x!=0){
            int dig = x % 10;
            ans = ans*10 + dig;
            x /= 10;
        }
        return ans;
    }
}