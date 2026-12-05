import sys

input = sys.stdin.readline

N = int(input())

cards = set(map(int, input().split()))

M = int(input())

check = list(map(int, input().split()))

ans = []

for c in check:
    if c in cards:
        ans.append("1")
    else:
        ans.append("0")

print(" ".join(ans))
