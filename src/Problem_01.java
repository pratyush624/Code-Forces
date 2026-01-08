/*
 Problem: Watermelon (Codeforces)

 Pete and his friend Billy bought a watermelon weighing w kilos.
 They want to divide it into two parts such that:
   - Each part has an even weight
   - Each part has a positive weight
   - The two parts do not have to be equal

 Input:
   A single integer w (1 ≤ w ≤ 100) — the weight of the watermelon.

 Output:
   Print "YES" if the watermelon can be divided into two even-weight parts.
   Print "NO" otherwise.

 Example:
   Input:
     8
   Output:
     YES

 Explanation:
   The watermelon can be divided into parts of 2 and 6 kilos
   (or 4 and 4 kilos), both of which are even and positive.
*/


import java.util.Scanner;

public class Problem_01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        /*
        If w is even AND w > 2 → YES
        Else → NO
        */
        if(w >= 4 && w % 2 == 0){
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
