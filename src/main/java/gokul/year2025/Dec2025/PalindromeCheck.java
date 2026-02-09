package gokul.year2025.Dec2025;

public class PalindromeCheck {
    // you need to validate if employee codes are palindromes (e.g., "ABA" → true, "ABC" → false). Write an efficient method. Time: O(n), Space: O(1).
    public static void main(String[] args) {
        String[] palindromes = new String[]{"PEAK","DEED","ABC","ABA","A","","racecar"};

        for(String palindrome : palindromes){
            if(palindromeCheck(palindrome))
                System.out.printf("%s is a palindrome%n", palindrome);
            else
                System.out.printf("%s is not a palindrome%n", palindrome);
        }
    }

    public static boolean palindromeCheck(String s) {
        if (s.isEmpty() || s.length() == 1)
            return false;
        int first = 0, last = s.length() - 1;

        for (; ; ++first, --last) {
            if (first == last)
                return true;
            if (s.charAt(first) != s.charAt(last)) {
                return false;
            }
            if(first>=last){
                return true;
            }
        }
    }
}
