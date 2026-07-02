class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Integer> map= new HashMap<>();
        for(int ch =0; ch < s.length(); ch++){
            char c = s.charAt(ch);
            map.put(c, map.getOrDefault(c, 0) + 1);

        }
        for(int i =0; i < s.length(); i++){
        if(map.get(s.charAt(i)) == 1){
            return i;
        }
        }
        return -1;
    }
    }
