class Solution {
    public boolean isPalindrome(String s) {
        boolean ispalin=false;
        String cleaned=s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String rev="";
        for(int i=cleaned.length()-1;i>=0;i--){
            rev+=cleaned.charAt(i);
        }
        if(cleaned.equals(rev)){
            ispalin=true;
        }
        return ispalin;
    }
}
