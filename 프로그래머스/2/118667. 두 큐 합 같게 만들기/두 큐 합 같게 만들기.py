from collections import deque

def solution(queue1, queue2):
    N = len(queue1)
    sum1 = sum(queue1)
    queue1 = deque(queue1)
    
    sum2 = sum(queue2)
    queue2 = deque(queue2)
    
    total = sum1 + sum2
    if total % 2 != 0:
        return -1
    
    half = total // 2
    
    answer = 0
    while answer <= N * 4:

        if sum1 == sum2:
            return answer
        if sum1 < sum2:
            a = queue2.popleft()
            sum2 -= a
            queue1.append(a)
            sum1 += a
            answer += 1
        elif sum2 < sum1:
            a = queue1.popleft()
            sum1 -= a
            queue2.append(a)
            sum2 += a
            answer += 1
    
    return -1