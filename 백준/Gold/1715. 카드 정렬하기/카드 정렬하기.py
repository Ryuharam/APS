import heapq
import sys

input = sys.stdin.readline

N = int(input())
hq = []

for _ in range(N):
    heapq.heappush(hq, int(input()))

ans = 0

while len(hq) > 1:
    tmp = heapq.heappop(hq) + heapq.heappop(hq)
    ans += tmp
    heapq.heappush(hq, tmp)

print(ans)
