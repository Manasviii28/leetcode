class Solution {
    public boolean isPalindrome(String s) {
        String clean = "";

        for (int k = 0; k < s.length(); k++) {
            char ch = s.charAt(k);

            if (Character.isLetterOrDigit(ch)) {
                clean += Character.toLowerCase(ch);
            }
        }
        int i=0;
        int j=clean.length()-1;
        while(i<j){
            if(clean.charAt(i)!=clean.charAt(j)){
                return false;
            }
            i++;
            j--;
            
        }
        return true;
        
    }
}