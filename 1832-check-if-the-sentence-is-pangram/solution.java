class Solution {
    public boolean checkIfPangram(String sentence) {
        Set<Character>HashSet =new HashSet<>();
        for(int i=0;i<sentence.length();i++){
            char ch=sentence.charAt(i);
            HashSet.add(ch);
        }return HashSet.size()==26;
        
    }
}