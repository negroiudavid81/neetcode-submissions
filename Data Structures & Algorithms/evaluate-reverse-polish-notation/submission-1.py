class Solution:
    def evalRPN(self, tokens: List[str]) -> int:
        stack = []
        for i in tokens:
            if i in ("+", "-", "*", "/"):
                if i == "+":
                    x = int(stack.pop())
                    y = int(stack.pop())
                    stack.append(y+x)
                if i == "-":
                    x = int(stack.pop())
                    y = int(stack.pop())
                    stack.append(y-x)
                if i == "/":
                    x = int(stack.pop())
                    y = int(stack.pop())
                    stack.append(y/x)
                if i == "*":
                    x = int(stack.pop())
                    y = int(stack.pop())
                    stack.append(y*x)
            else:
                stack.append(int(i))
        return int(stack.pop())