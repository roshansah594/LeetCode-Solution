class Solution:
    def removeDuplicateLetters(self, s: str) -> str:
        stack=[]
        freq={}
        
        for i in s:
            freq[i]=freq.get(i,0)+1
        seen=set()

        for i in s:
            freq[i]-=1
            if i in seen:
                continue

            while stack and i<stack[-1] and freq[stack[-1]]>0:
                seen.remove(stack.pop())
            stack.append(i)
            seen.add(i)
        return"".join(stack)