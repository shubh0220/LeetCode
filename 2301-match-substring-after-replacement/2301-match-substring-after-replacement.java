class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();
        Map<Character,Set<Character>> map = new HashMap<>();
        for(char[] x : mappings){
            char from = x[1];
            char to = x[0];
            map.computeIfAbsent(from, k->new HashSet<>()).add(to);
        }
        for(int i=0;i<=m-n;i++){
            boolean ans = true;
            for(int j=0;j<n;j++){
                char c1 = s.charAt(i+j);
                char c2 = sub.charAt(j);
                if(c1 != c2 && !map.getOrDefault(c1, Collections.emptySet()).contains(c2)){
                    ans = false;
                    break;
                }
            }
            if(ans) return true;
        }
        return false;
    }
}