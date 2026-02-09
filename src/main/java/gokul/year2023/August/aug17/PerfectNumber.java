package gokul.year2023.August.aug17;

class PerfectNumber {
    public static void main(String[] args) {
        int n = 6;
//        findAllPerfectNumberUnder(n);
//        isGivenNumberAPerfectNumber(n);
//        newSol(n);
        if(isPerfect(n)){
            System.out.printf("%d is a perfect number%n", n);
        }
    }

    private static void isGivenNumberAPerfectNumber(int n) {
        int sum = 0;
        for (int i = 1; i < (n / 2) + 1; i++) {
            if (n % i == 0)
                sum += i;
        }

        if (sum == n)
            System.out.printf("%d is a perfect number%n", n);
        else
            System.out.printf("%d is not a perfect number", n);
    }

    private static void newSol(int n) {
        int iterationCount=0;
        for (int i = 1; i < n; i++) {
            ++iterationCount;
            int sum = 0;
            for (int j = i - 1; j >= 1; j--) {
                ++iterationCount;
                if (i % j == 0)
                    sum += j;
            }

            if (sum == i)
                System.out.printf("%d is a perfect number%n", i);
        }
            System.out.println("Iteration Count:" + iterationCount);
    }

    private static boolean isPerfect(int n) {
        if (n <= 1) return false;
        int sum = 1;  // 1 is always a divisor
        for (int i = 2; i * i <= n; i++) {  // Only to √n
            if (n % i == 0) {
                sum += i;
                if (i != n / i)  // Add pair unless perfect square
                    sum += n / i;
            }
        }
        return sum == n;
    }

    private static void findAllPerfectNumberUnder(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            sum = 0;
            for (int j = i; j >= 1; j--) {
                if (i % j == 0 && i != j)
                    sum += j;
            }

            if (sum == i)
                System.out.println(sum);
        }
    }
}