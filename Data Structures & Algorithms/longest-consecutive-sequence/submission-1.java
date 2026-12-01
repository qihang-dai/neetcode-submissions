class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }

        int res = 0;

        for(int n : nums){

            if(!set.contains(n - 1)){
                int strike = 1;
                while(set.contains(n+1)){
                    n = n + 1;
                    strike++;
                }
                res = Math.max(res, strike);
            }

        }
        return res;

    }
}
