# Problem: 466A. Cheap Travel
# Link: https://codeforces.com/problemset/problem/466/A

n, m, a, b = map(int, input().split())
print(min(n * a, (n // m) * b + (n % m) * a, ((n + m - 1) // m) * b))
