class Solution {
    public String group(String s,int k){
        StringBuilder temp= new StringBuilder();
        int sum=0;
        for(int i=0;i<s.length();i++){
            sum+=s.charAt(i)-'0';
            if((i+1)%k==0 || i==s.length()-1){
                
                temp.append(sum);
                sum=0;
            }
        }return temp.toString();
     
        
        
          

    }






    public String digitSum(String s, int k) {
        while(s.length()>k){
            s=group(s,k);
        }return s;
    }
        
    
}