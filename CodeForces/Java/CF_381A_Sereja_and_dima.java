//  Problem: 381A. Sereja and Dima
//  Link: https://codeforces.com/problemset/problem/381/A

import java.util.*;

class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int[] cards = new int[n];
    for (int i = 0; i < n; i++) {
      cards[i] = scan.nextInt();
    }
    scan.close();

    int left = 0;
    int right = n - 1;
    int sereja = 0;
    int dima = 0;
    boolean serejaTurn = true;

    while (left <= right) {
      int chosen;
      if (cards[left] > cards[right]) {
        chosen = cards[left];
        left++;
      } else {
        chosen = cards[right];
        right--;
      }

      if (serejaTurn) {
        sereja += chosen;
      } else {
        dima += chosen;
      }
      serejaTurn = !serejaTurn;
    }

    System.out.println(sereja + " " + dima);
  }
}
