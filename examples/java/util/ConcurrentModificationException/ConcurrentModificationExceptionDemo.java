import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/**
 * ConcurrentModificationException 示例：构造器、fail-fast 迭代与合法的迭代器删除。
 */
public class ConcurrentModificationExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ConcurrentModificationException noArg = new ConcurrentModificationException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ConcurrentModificationException withMessage = new ConcurrentModificationException("遍历时集合被修改");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalStateException root = new IllegalStateException("列表被并发修改");
        ConcurrentModificationException withCause = new ConcurrentModificationException("遍历失败", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        ConcurrentModificationException nullCause = new ConcurrentModificationException("遍历失败", null);
        System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());

        section("constructors-cause");
        ConcurrentModificationException causeOnly = new ConcurrentModificationException(root);
        System.out.println("getMessage() -> " + causeOnly.getMessage());
        System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));

        section("constructors-null-message");
        ConcurrentModificationException nullMessage = new ConcurrentModificationException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));

        section("fail-fast-foreach");
        List<String> list = new ArrayList<String>();
        list.add("a");
        list.add("b");
        list.add("c");
        try {
            for (String s : list) {
                if ("a".equals(s)) {
                    list.remove(s);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("遍历中直接删除抛出 -> " + e.getClass().getName());
            System.out.println("是 ConcurrentModificationException -> "
                    + (e instanceof ConcurrentModificationException));
        }

        section("fail-fast-iterator-remove-ok");
        List<String> safe = new ArrayList<String>();
        safe.add("a");
        safe.add("b");
        safe.add("c");
        Iterator<String> it = safe.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if ("b".equals(s)) {
                it.remove();
            }
        }
        System.out.println("用 Iterator.remove() 删除后 -> " + safe);
    }
}
