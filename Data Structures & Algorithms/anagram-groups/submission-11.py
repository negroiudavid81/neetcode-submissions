class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        mydict = {}
        for s in strs:
            so = "".join(sorted(s))
            if so not in mydict:
                mydict[so]=[]
            mydict.get(so).append(s)
        ans = []
        for s in mydict.values():
            ans.append(s)
        return ans
        