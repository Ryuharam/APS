import sys

input = sys.stdin.readline

N = int(input())

meetings = [[] for _ in range(N)]

for i in range(N):
    meetings[i] = list(map(int, input().split()))

meetings.sort(key=lambda x: (x[1], x[0]))

cnt = 0
time = 0
for meeting in meetings:
    if time <= meeting[0]:
        time = meeting[1]
        cnt += 1

print(cnt)
