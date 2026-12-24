class Solution:
    def replaceElements(self, arr: List[int]) -> List[int]:
        rMax = -1
        ans = arr.copy()
        for i in range(len(arr) - 1, -1, -1):
            ans[i] = rMax
            rMax = max(arr[i], rMax)
        return ans
