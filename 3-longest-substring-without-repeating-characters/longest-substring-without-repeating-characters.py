class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        
        seen = {}
        l = 0
        r = 0
        res = 0

        while r < len(s):

            curr = s[r]
            if curr in seen:
                l = max(l, seen[curr] + 1)

            seen[curr] = r
            res = max(res, r - l + 1)
            r += 1
        

        return res