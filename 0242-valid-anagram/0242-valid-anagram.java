class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> map=new HashMap<>();
        // firstly i will put the string inside the map for counting the number of times a character occur.

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        //reducing each character one by one so to know if the map will empty then it will shows that the string is anagram

        for(char ch:t.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)-1);

            if(map.get(ch)<0) return false;
        }
        return true;

    }
}