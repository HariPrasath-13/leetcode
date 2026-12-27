class Solution {
    public boolean lemonadeChange(int[] bills) {
        int f = 0;
        int ten = 0;
        int i = 0;

        while (i < bills.length) {
            if (bills[i] == 5) {
                f++;
            }
            else if (bills[i] == 10) {
                ten++;
                f--;
                if (f < 0) {
                    return false;
                }
            }
            else {
                if (ten >= 1 && f >= 1) {
                    f--;
                    ten--;
                }
                else if (f >= 3) {
                    f -= 3;
                }
                else {
                    return false;
                }
            }
            i++;
        }
        return true;
    }
}