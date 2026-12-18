import java.math.*;
class Solution {
    public String kthLargestNumber(String[] nums, int k) {
        List<BigInteger> Nums = new ArrayList<>();
        for(String n:nums) {
            Nums.add(new BigInteger(n));
        }
        Collections.sort(Nums);
        int x = Nums.size()-k;
        return String.valueOf(Nums.get(x));
        
    }
}