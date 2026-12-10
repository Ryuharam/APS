import sys

input = sys.stdin.readline

N = int(input())

A = list(map(int, input().split()))
A.sort()

l, r = 0, N - 1
ans = float("inf")

while l < r:
    sum_val = A[l] + A[r]
    if abs(sum_val) < abs(ans):
        ans = sum_val

    if sum_val < 0:
        l += 1
    elif sum_val > 0:
        r -= 1
    else:
        break

print(ans)
