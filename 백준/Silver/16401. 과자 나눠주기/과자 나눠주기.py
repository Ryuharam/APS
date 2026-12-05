import sys

input = sys.stdin.readline

M, N = list(map(int, input().split()))

snacks = list(map(int, input().split()))

if sum(snacks) < M:
    print(0)
    sys.exit()

l, r = 1, max(snacks) + 1

while l < r:
    m = (l + r) // 2

    cnt = 0

    cnt = sum(snack // m for snack in snacks)

    if cnt >= M:
        l = m + 1
    else:
        r = m

print(l - 1)
