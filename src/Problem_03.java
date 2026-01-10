/*
 Problem: A. Team (Codeforces)

 Three friends — Petya, Vasya, and Tonya — decided to form a team
 and participate in programming contests.

 For each problem, they will write a solution only if
 at least two of them are sure about the solution.

 Input:
   - The first line contains an integer n (1 ≤ n ≤ 1000),
     the number of problems.
   - The next n lines contain three integers (0 or 1),
     representing whether Petya, Vasya, and Tonya are sure
     about the solution to that problem.

 Output:
   - Print a single integer: the number of problems
     the friends will implement.

 Example:
   Input:
     3
     1 1 0
     1 1 1
     1 0 0

   Output:
     2
*/

import java.util.Scanner;

public class Problem_03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numberOfProblems = sc.nextInt();
        int count = 0; // number of problem the friends will implement

        for(int i = 0; i < numberOfProblems; i++){
            int petya = sc.nextInt();
            int vasya = sc.nextInt();
            int tonya = sc.nextInt();

            if(petya + vasya + tonya >= 2) {
                count++;
            }
        }
        System.out.println(count);
    }
}
