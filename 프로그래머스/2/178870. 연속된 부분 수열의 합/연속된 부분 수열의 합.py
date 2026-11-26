def solution(sequence, k):
    answer = []
    l, r, tmp = 0, 0, sequence[0]
    N = len(sequence)
    min_len = N + 1

    while l <= r and r < N:
        if tmp < k and r+1 < N:
            r += 1
            tmp += sequence[r]
        elif k < tmp:
            tmp -= sequence[l]
            l += 1
        elif tmp == k and r-l+1 < min_len:
            min_len = r-l+1
            answer = [l, r]
        else:
            tmp -= sequence[l]
            l += 1
            
    return answer
