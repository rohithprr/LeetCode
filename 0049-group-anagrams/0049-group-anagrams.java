class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        int n=strs.length,i,j,k;
        boolean[] visited=new boolean[n];
        for(i=0;i<n;i++){
            if(visited[i])
                continue;
            List<String> temp=new ArrayList<>();
            temp.add(strs[i]);
            String temp1=strs[i];
            for(j=i+1;j<n;j++){
                String temp2=strs[j];
                if(visited[j] || temp1.length()!=temp2.length())
                    continue;
                String copy=temp1;
                for(k=0;k<temp2.length();k++){
                    int index=copy.indexOf(temp2.charAt(k));
                    if(index==-1)
                        break;
                    copy=copy.substring(0,index)+copy.substring(index+1);
                }
                if(k==temp2.length()){
                    visited[j]=true;
                    temp.add(strs[j]);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}