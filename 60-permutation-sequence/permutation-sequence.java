class Solution {
    String getPermutation(int n, int k) {
        String up = "";
        for (int i = 1; i <= n; i++) {
            up += (char)(i + '0');
        }

        return factCheck("", up, k);
    }

    String factCheck(String p, String up, int k){
        if(up.isEmpty()){
            return p;
        }

        int i = 1;
        int j = 0;
        int fact = fact(up.length()-1);
        while(j < k){
            j = fact*i;
            if(j < k){
                i++;
            }
        }

        k -= fact*(i-1);
        return factCheck(p + up.charAt(i-1), up.substring(0,i-1) + up.substring(i), k);
    }

    static int fact(int n) {
        return (n <= 1) ? 1 : n * fact(n - 1);
    }
}