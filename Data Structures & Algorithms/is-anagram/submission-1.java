class Solution {
    public boolean isAnagram(String s, String t) {
        ArrayList <Character> string2 = new ArrayList<>();
        ArrayList <Character> string1 = new ArrayList<>();
        for(char c : s.toCharArray()){
            string1.add(c);
        }
        for(char c : t.toCharArray()){
            string2.add(c);
        }

        if(s.length()!=t.length()){
            return false;
        }
      
        for(int j = 0; j < s.length(); j++){
            if(string2.contains(s.charAt(j))){
                char current = s.charAt(j);
                string2.remove(string2.indexOf(current));
            }
            else{
                return false;
            }
        }
        return true;
    }
}
