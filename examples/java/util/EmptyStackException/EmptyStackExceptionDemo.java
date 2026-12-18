import java.util.EmptyStackException;
import java.util.Stack;

/**
 * EmptyStackException 示例：构造器与空栈操作。
 */
public class EmptyStackExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        EmptyStackException e = new EmptyStackException();
        System.out.println("getMessage() -> " + e.getMessage());
        System.out.println("getCause()   -> " + e.getCause());
        System.out.println("toString()   -> " + e);

        section("stack-pop-empty");
        Stack<String> stack = new Stack<String>();
        try {
            stack.pop();
        } catch (EmptyStackException ex) {
            System.out.println("空栈 pop() 抛出 -> " + ex.getClass().getName());
            System.out.println("是 RuntimeException -> " + (ex instanceof RuntimeException));
        }
        try {
            stack.peek();
        } catch (EmptyStackException ex) {
            System.out.println("空栈 peek() 抛出 -> " + ex.getClass().getName());
        }

        section("stack-push-pop-ok");
        Stack<String> ok = new Stack<String>();
        ok.push("底层");
        ok.push("顶层");
        System.out.println("pop() -> " + ok.pop());
        System.out.println("剩余 -> " + ok);
    }
}
