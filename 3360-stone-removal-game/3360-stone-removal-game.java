class Solution {
    public boolean canAliceWin(int n) {
        
        int prev =10;
        boolean turn = true;
        while(n>0){
            if(n>=prev){
                turn = !turn;
            }
            n=n-prev;
            prev--;

        }
        return !turn;
        
    }
}