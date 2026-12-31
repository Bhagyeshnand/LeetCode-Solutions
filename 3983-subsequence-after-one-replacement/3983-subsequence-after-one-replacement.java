class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        int[] left = new int[m];
        int[] right = new int[m];
        java.util.Arrays.fill(left,-1);
        int j=0;
        for (int i=0; i<m; i++){
            while (j<n && s.charAt(i) != t.charAt(j)){
                j++;
            }
            if (j==n){
                break;
            }
            left[i]=j;
            j++;
        }
        if (left[m-1] != -1){
            return true;
        }
        java.util.Arrays.fill(right,-1);
        j=n-1;
        for (int i=m-1; i>=0; i--){
            while (j>=0 && s.charAt(i) != t.charAt(j)){
                j--;
            }
            if (j<0){
                break;
            }
            right[i]=j;
            j--;
        }
        for (int i=0; i<m; i++){
            int prefix = (i==0) ? -1 : left[i-1];
            int suffix = (i==m-1) ? n : right[i+1];
            if ((i==0 || prefix != -1) && (i==m-1 || suffix != -1) && suffix-prefix>1){
                return true;
            }
        }
        return false;
    }
}