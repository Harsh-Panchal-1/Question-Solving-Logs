//  Problem: 466A. Cheap Travel
//  Link: https://codeforces.com/problemset/problem/466/A

import java.util.*;

class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int m = scan.nextInt();
    int a = scan.nextInt();
    int b = scan.nextInt();
    scan.close();

    int allSingle = n * a;
    int mixed = (n / m) * b + (n % m) * a;
    int allSpecial = ((n + m - 1) / m) * b;

    int min = Math.min(allSingle, Math.min(mixed, allSpecial));
    System.out.println(min);
  }
}
