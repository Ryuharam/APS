import sys

input = sys.stdin.readline


def is_exist(num: int):
    l, r = 0, N

    while l < r:
        mid = (l + r) // 2
        if cards[mid] == num:
            return 1
        elif cards[mid] < num:
            l = mid + 1
        else:
            r = mid

    return 0


N = int(input())

cards = list(map(int, input().split()))
cards.sort()

M = int(input())

check = list(map(int, input().split()))

ans = []

for c in check:
    ans.append(is_exist(c))

print(" ".join(map(str, ans)))
