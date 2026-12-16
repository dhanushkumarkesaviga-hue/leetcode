class Solution {
    public boolean wordBreak(String s, List<String> dict) {
          boolean[] f = new boolean[s.length() + 1];
          HashSet <String> set= new HashSet<>(dict);
        f[0] = true;
        for(int i=1; i <= s.length(); i++){
            for(int j=0; j < i; j++){
                if(f[j] && set.contains(s.substring(j, i))){
                    f[i] = true;
                    break;
                }
            }
        }
        
        return f[s.length()];
    }
}