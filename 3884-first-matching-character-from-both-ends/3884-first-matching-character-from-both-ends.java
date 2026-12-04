class Solution {
    public int firstMatchingIndex(String s) {
        int res=Integer.MAX_VALUE;
        int n=s.length();

        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                res=Math.min(res,i);
            }
        }
        return res==Integer.MAX_VALUE?-1:res;
    }
}