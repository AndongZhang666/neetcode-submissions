class Solution {
    public int evalRPN(String[] tokens) {
        if (tokens.length == 1) return Integer.parseInt(tokens[0]);
        ArrayDeque<String> stack = new ArrayDeque<>();
        ArrayDeque<Integer> tempStack = new ArrayDeque<>();
        for (int i = tokens.length - 1; i >= 0; i--){
            stack.push(tokens[i]);
        }
        while(!stack.isEmpty()){
            String item = stack.pop();
            switch (item){
                case "+", "-", "*", "/" -> {
                    int num1 = tempStack.pop();
                    int num2 = tempStack.pop();
                    switch (item) {
                        case "+" -> tempStack.push(num2 + num1);
                        case "-" -> tempStack.push(num2 - num1);
                        case "*" -> tempStack.push(num2 * num1);
                        case "/" -> tempStack.push(num2 / num1);
                        default -> tempStack.push(0);
                    }
                }
                default -> tempStack.push(Integer.parseInt(item));
            }
        }
        return tempStack.pop();
    }
}
