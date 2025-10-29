//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

class Solution{
    public int lengthOfLastWord(String word){
        int right=word.length()-1;
        while (right>=0 && word.charAt(right) ==' '){
            right--;
        }
        int left=right;
        while (left>=0 && word.charAt(left)!=' '){
            left--;
        }
        return right-left;
    }
}

public class Main {
    public static void main(String[] args) {
        // Example 1: Normal case
        Solution solution = new Solution();

        System.out.println(solution.lengthOfLastWord("Hello World")); // Expected output: 5

        // Example 2: Trailing spaces
        System.out.println(solution.lengthOfLastWord("   fly me   to   the moon  ")); // Expected output: 4

        // Example 3: Single word
        System.out.println(solution.lengthOfLastWord("luffy")); // Expected output: 5

        // Example 4: Word with leading spaces
        System.out.println(solution.lengthOfLastWord("   a")); // Expected output: 1

        // Example 5: Empty string (edge case)
        System.out.println(solution.lengthOfLastWord("")); // Expected output: 0

        // Example 6: Only spaces
        System.out.println(solution.lengthOfLastWord("     ")); // Expected output: 0

    }
}