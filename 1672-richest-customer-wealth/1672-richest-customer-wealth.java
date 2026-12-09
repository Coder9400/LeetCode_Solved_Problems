class Solution {
    public int maximumWealth(int[][] accounts) {
        int sum = 0;
        for(int i=0;i<accounts.length;i++){
            int sum1 = 0;
            for(int j=0;j<accounts[i].length;j++){
                sum1 += accounts[i][j];
            }
            if(sum1>=sum){
                sum = sum1;
            }
        }
        return sum;
    }
}