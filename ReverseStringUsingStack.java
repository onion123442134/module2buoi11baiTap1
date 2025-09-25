import java.util.Stack;

public class ReverseStringUsingStack {
    public static void main(String[] args) {
        String input = "Hello World from Java";
        System.out.println("Chuỗi ban đầu: " + input);

        String[] words = input.split(" ");
        Stack<String> stack = new Stack<>();

        for (String word : words) {
            stack.push(word);
        }

        StringBuilder output = new StringBuilder();
        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }

        System.out.println("Chuỗi sau khi đảo ngược: " + output.toString().trim());
    }
}
