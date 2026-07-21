class Solution {
    public String longestCommonPrefix(String[] strs) {
        String lcp=strs[0];
        for(int i=0;i<strs.length;i++){
            while(!strs[i].equals(lcp)){
                if(strs[i].length()>lcp.length()){
                    strs[i]=strs[i].substring(0,strs[i].length()-1);
                }else if(lcp.length()>strs[i].length()){
                    lcp=lcp.substring(0,lcp.length()-1);
                }else{
                    strs[i]=strs[i].substring(0,strs[i].length()-1);
                    lcp=lcp.substring(0,lcp.length()-1);
                }
            }
        }
        return lcp;
        }
    }
