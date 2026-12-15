class Solution {
    public boolean isValid(String s) {
        if(s.length()==0 || s.length()==1) return false;
        Stack<Character> stiva=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='{' || s.charAt(i)=='[' || s.charAt(i)=='(')
            stiva.push(s.charAt(i));
            else
            {
                if(stiva.size()==0 ) return false;
                Character scos=stiva.pop();
                if(s.charAt(i)==')'&& scos!='(') return false;
                else
                 if(s.charAt(i)==']'&& scos!='[') return false;
                 else
                  if(s.charAt(i)=='}'&& scos!='{') return false;
            }
        }
        return stiva.isEmpty(); 
    }
}
