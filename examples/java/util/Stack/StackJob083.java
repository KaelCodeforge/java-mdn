import java.util.EmptyStackException;
import java.util.Stack;

/**
 * Stack 成员示例：构造、push、pop、peek、empty、search。
 */
public class StackJob083 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void secClassOverview() {
        section("class-overview");
        Stack<String> stack = new Stack<String>();
        stack.push("甲");
        stack.push("乙");
        System.out.println("栈顶 peek: " + stack.peek());
        System.out.println("pop 取出: " + stack.pop());
        System.out.println("剩余内容: " + stack);
    }

    static void secConstructor() {
        section("Stack-constructor");
        Stack<String> stack = new Stack<String>();
        System.out.println("新建 stack empty(): " + stack.empty());
        System.out.println("新建 stack size(): " + stack.size());
    }

    static void secEmpty() {
        section("empty-basic");
        Stack<String> stack = new Stack<String>();
        System.out.println("初始 empty(): " + stack.empty());
        stack.push("甲");
        System.out.println("push 后 empty(): " + stack.empty());
        stack.pop();
        System.out.println("pop 后 empty(): " + stack.empty());
    }

    static void secPush() {
        section("push-basic");
        Stack<String> stack = new Stack<String>();
        String item = "甲";
        String returned = stack.push(item);
        System.out.println("push 返回原参数: " + (returned == item));
        System.out.println("push 等同 addElement，首个元素: " + stack.firstElement());
        stack.push("乙");
        System.out.println("栈顶是后进元素: " + stack.peek());
    }

    static void secPop() {
        section("pop-basic");
        Stack<String> stack = new Stack<String>();
        stack.push("甲");
        stack.push("乙");
        stack.push("丙");
        System.out.println("pop 顺序: " + stack.pop() + ", " + stack.pop() + ", " + stack.pop());
    }

    static void secPopEmpty() {
        section("pop-empty");
        Stack<String> stack = new Stack<String>();
        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("空栈 pop 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secPeek() {
        section("peek-basic");
        Stack<String> stack = new Stack<String>();
        stack.push("甲");
        stack.push("乙");
        System.out.println("peek 返回栈顶: " + stack.peek());
        System.out.println("peek 不删除: " + stack);
        stack.pop();
        System.out.println("弹出一个后 peek: " + stack.peek());
    }

    static void secPeekEmpty() {
        section("peek-empty");
        Stack<String> stack = new Stack<String>();
        try {
            stack.peek();
        } catch (EmptyStackException e) {
            System.out.println("空栈 peek 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secSearch() {
        section("search-basic");
        Stack<String> stack = new Stack<String>();
        stack.push("甲");
        stack.push("乙");
        stack.push("丙");
        System.out.println("search(丙) 栈顶距离 1: " + stack.search("丙"));
        System.out.println("search(甲) 栈底距离 3: " + stack.search("甲"));
        System.out.println("search(丁) 不在栈中: " + stack.search("丁"));
    }

    static void secSearchDuplicate() {
        section("search-duplicate-nearest-top");
        Stack<String> stack = new Stack<String>();
        stack.push("甲");
        stack.push("乙");
        stack.push("甲");
        System.out.println("重复元素返回离栈顶最近的: " + stack.search("甲"));
        System.out.println("用 equals 比较: " + stack.search(new String("乙")));
        System.out.println("search(null) 不在栈中: " + stack.search(null));
    }

    public static void main(String[] args) {
        secClassOverview();
        secConstructor();
        secEmpty();
        secPush();
        secPop();
        secPopEmpty();
        secPeek();
        secPeekEmpty();
        secSearch();
        secSearchDuplicate();
    }
}
