import sys

input = sys.stdin.readline

N, K = list(map(int, input().split()))

A = [int(input()) for _ in range(N)]
A.sort(reverse=True)

cnt = 0

for i in range(N):
    cnt += K // A[i]
    K %= A[i]

print(cnt)
