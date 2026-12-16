import sys
from collections import deque

input = sys.stdin.readline

M, N = map(int, input().split())
city = [list(map(int, input().split())) for _ in range(N)]

dfs = deque([(0, 0)])

dr = [1, 0]
dc = [0, 1]

if N == 1 and M == 1:
    print("Yes")
    sys.exit()

while dfs:
    r, c = dfs.pop()

    for d in range(2):
        nr, nc = r + dr[d], c + dc[d]

        if (
            nr < 0
            or N <= nr
            or nc < 0
            or M <= nc
            or city[nr][nc] == -1
            or city[nr][nc] == 0
        ):
            continue

        if nr == N - 1 and nc == M - 1:
            print("Yes")
            sys.exit()

        dfs.append((nr, nc))
        city[nr][nc] = -1

print("No")
