class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length();
        while(left < right){
            if(s.charAt(left) == s.charAt(right-left-1)) return left;
            left++;
        }

        return -1;
    }
}