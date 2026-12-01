# Problem: 381A. Sereja and Dima
# Link: https://codeforces.com/problemset/problem/381/A

n = int(input())
cards = list(map(int, input().split()))
left = 0
right = n - 1
sereja = 0
dima = 0
choosen = 0
serejaTurn = True

while (left<=right):
  if (cards[left]<cards[right]):
    choosen = cards[right]
    right-=1
  else:
    choosen = cards[left]
    left+=1
  
  if (serejaTurn):
    sereja+=choosen
  else:
    dima+=choosen

  serejaTurn = not serejaTurn

print(f"{sereja} {dima}")
  