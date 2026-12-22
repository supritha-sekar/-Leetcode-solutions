class Solution {
    public int minDeletion(String s, int k) {
     
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        int index=0;

        for (int i = 25; i >= 0; i--) {
            if (freq[i] == 0) {
                index=i+1;
                break;
            }
            distinct++;
        }
        int diff=26-index;
        int o=diff-k;
        int i=index;
        int sum=0;
        while(i<index+o){
              sum+=freq[i];
              i++;
        }
    
    return sum;
    }
}