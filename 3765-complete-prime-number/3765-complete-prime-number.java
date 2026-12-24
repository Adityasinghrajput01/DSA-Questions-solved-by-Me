class Solution {
    public boolean completePrime(int num) {
        String s = String.valueOf(num);
        int n = s.length();
        for (int k=1;k<=n;k++) {
            int prefix = Integer.parseInt(s.substring(0, k));
            int suffix = Integer.parseInt(s.substring(n - k));
            if (!isPrime(prefix) || !isPrime(suffix))
                return false;
        }
        return true;
    }
    public boolean isPrime(int n) {
        if (n<2)
            return false;
        for (int i=2;i<=n/i;i++) {
            if (n%i==0)
                return false;
        }
        return true;
    }
}