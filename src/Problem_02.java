/*
 Problem: A. Way Too Long Words (Codeforces)

 Some words are so long that writing them repeatedly becomes tiresome.
 A word is considered too long if its length is strictly greater than 10 characters.

 For every too-long word, replace it with an abbreviation formed as:
   - First letter of the word
   - Number of letters between the first and last letter
   - Last letter of the word

 Words with length 10 or less should remain unchanged.

 Input:
   The first line contains an integer n (1 ≤ n ≤ 100),
   followed by n lines, each containing a single word.
   Each word consists only of lowercase Latin letters
   and has a length between 1 and 100 characters.

 Output:
   Print n lines.
   The i-th line should contain the processed form of the i-th input word.

 Example:
   Input:
     4
     word
     localization
     internationalization
     pneumonoultramicroscopicsilicovolcanoconiosis

   Output:
     word
     l10n
     i18n
     p43s
*/


import java.util.Scanner;

public class Problem_02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // number of words

        while(n-- > 0) {
            String word = sc.next();
            if(word.length() <= 10) {
                System.out.println(word);
            } else {
                Character firstCharacter = word.charAt(0);
                Character lastCharacter = word.charAt(word.length() - 1);
                int totalNumberOfMiddleCharacters = word.length() - 2;
                System.out.println(firstCharacter + "" + totalNumberOfMiddleCharacters + lastCharacter);
            }
        }
    }
}
