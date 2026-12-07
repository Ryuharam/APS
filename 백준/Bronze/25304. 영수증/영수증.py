import sys

input = sys.stdin.readline

X = int(input())
N = int(input())

tmp = 0
for _ in range(N):
    a, b = map(int, input().split())
    tmp += a * b

print("Yes" if tmp == X else "No")
