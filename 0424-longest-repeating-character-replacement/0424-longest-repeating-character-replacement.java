class Solution {
    public int characterReplacement(String s, int k) {
        int hash[] = new int[26];
        Arrays.fill(hash,0);
        int l =0,r=0,maxLen=0,maxFreq=0;
        int n =s.length();
        while(r<n){
            hash[s.charAt(r)-'A']++;
            maxFreq = Math.max(maxFreq,hash[s.charAt(r)-'A']);
            if((r-l+1)-maxFreq>k){
                hash[s.charAt(l)-'A']--;
                for(int i=0;i<26;i++){
                    maxFreq = Math.max(maxFreq,hash[i]);
                }
                l++;
            }
            if((r-l+1)-maxFreq<=k){
                maxLen = Math.max(maxLen,r-l+1);
            }
            r++;
        }
        return maxLen;

    }
}