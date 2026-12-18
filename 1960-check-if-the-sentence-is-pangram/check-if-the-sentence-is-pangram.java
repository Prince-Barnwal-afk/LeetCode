class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> seen = new HashSet<>();

        for(int i = 0; i < sentence.length(); i++){
            char ch = sentence.charAt(i);
            seen.add(ch);
        }
        return seen.size() == 26;
    }
}