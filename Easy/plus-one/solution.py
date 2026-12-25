class Solution:
    def plusOne(self, digits: List[int]) -> List[int]:
        k = 0
        j = 0
        for i in digits[::-1]:
            k = k + (i*pow(10,j))
            j+=1
        k += 1
        return [int(i) for i in str(k)]
