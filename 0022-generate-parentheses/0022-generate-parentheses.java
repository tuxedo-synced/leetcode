class Solution {

    void recurrUtility(List<String> result , int oC , int cC , String temp , int n){
        if(oC == n && cC == n){
            result.add(temp);
            return;
        }
        if(oC < n){
            recurrUtility(result,oC+1,cC,temp+"(",n);
        }
        if(cC < oC){
            recurrUtility(result,oC,cC+1,temp+")",n);
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        int oC = 0 , cC = 0 ;
        String temp = "";
        recurrUtility(result,oC,cC,temp,n);
        return result ;
    }
}