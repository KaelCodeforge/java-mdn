import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;
import java.util.Stack;

/** NoSuchElementException：常见触发场景与两个构造器。 */
public class NoSuchElementExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        List<String> one = new ArrayList<String>();
        one.add("only");
        Iterator<String> it = one.iterator();
        System.out.println("第一次 next() -> " + it.next());
        try {
            it.next();
        } catch (NoSuchElementException e) {
            System.out.println("越界 next() 抛出 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("iterator-empty");
        Iterator<String> emptyIt = Collections.<String>emptyList().iterator();
        try {
            emptyIt.next();
        } catch (NoSuchElementException e) {
            System.out.println("空集合的 next() -> " + e.getClass().getSimpleName());
        }

        section("optional-get");
        try {
            Optional.<String>empty().get();
        } catch (NoSuchElementException e) {
            System.out.println("Optional.empty().get() -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("queue-remove");
        try {
            new ArrayDeque<String>().remove();
        } catch (NoSuchElementException e) {
            System.out.println("空队列 remove() -> " + e.getClass().getName());
        }

        section("scanner-next");
        Scanner scanner = new Scanner("");
        try {
            scanner.next();
        } catch (NoSuchElementException e) {
            System.out.println("空输入 next() -> " + e.getClass().getName());
        } finally {
            scanner.close();
        }

        section("stack-not-same");
        Stack<String> stack = new Stack<String>();
        try {
            stack.pop();
        } catch (RuntimeException e) {
            System.out.println("空栈 pop() 抛出 -> " + e.getClass().getName());
            System.out.println("是 NoSuchElementException -> " + (e instanceof NoSuchElementException));
        }

        section("constructors-no-arg");
        NoSuchElementException noArg = new NoSuchElementException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NoSuchElementException withMessage = new NoSuchElementException("没有更多元素了");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);
        NoSuchElementException nullMessage = new NoSuchElementException((String) null);
        System.out.println("消息为 null 时 getMessage() -> " + nullMessage.getMessage());
    }
}
