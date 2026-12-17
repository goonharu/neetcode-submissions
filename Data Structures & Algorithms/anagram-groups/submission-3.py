class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        groups = {} 
        for s in strs:
            count = [0] * 26
            for c in s:
                count[ord(c) - ord('a')] += 1
            k = tuple(count)
            if k in groups:
                groups[k].append(s)
            else:
                groups[k] = [s]
        return list(groups.values())
