class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        sdict = {}
        for i in s:
            if i not in sdict:
                sdict[i] = 0
            sdict[i] +=1 
        for i in t:
            if i not in sdict:
                return False
            sdict[i] -=1
        return not any(val != 0 for val in sdict.values())
        
            
        