//  Problem: 731A. A Night at the museum
//  Link: https://codeforces.com/problemset/problem/731/A

import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    String s = scan.next();
    scan.close();

    char curr = 'a';
    int moves = 0;

    for (int i = 0; i < s.length(); i++) {
      char target = s.charAt(i);
      int diff = Math.abs(target - curr);
      moves += Math.min(diff, 26 - diff);
      curr = target;
    }

    System.out.println(moves);
  }
}
