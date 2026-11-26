class Solution {
    public boolean canAliceWin(int n) {
        if(n<10){
            return false;
        }
        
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