class Solution {
    public int calPoints(String[] operations) {
        int[] stack = new int[operations.length];
        int top = 0;

        for (String op : operations) {
            switch (op) {
                case "C":
                    top--;
                    break;

                case "D":
                    stack[top] = 2 * stack[top - 1];
                    top++;
                    break;

                case "+":
                    stack[top] = stack[top - 1] + stack[top - 2];
                    top++;
                    break;

                default:
                    stack[top] = Integer.parseInt(op);
                    top++;
            }
        }

        int sum = 0;

        for (int i = 0; i < top; i++) {
            sum += stack[i];
        }

        return sum;
    }
}