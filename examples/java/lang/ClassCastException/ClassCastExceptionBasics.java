import java.util.ArrayList;
import java.util.List;

/**
 * ClassCastException 类页示例。
 */
public class ClassCastExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("cast-failure");
        Object x = new Integer(0);
        try {
            String s = (String) x;
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("(String) new Integer(0) -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("generics-erasure");
        List<Object> values = new ArrayList<Object>();
        values.add(new Integer(7));
        Object first = values.get(0);
        try {
            String text = (String) first;
            System.out.println(text);
        } catch (ClassCastException e) {
            System.out.println("Integer 强转 String -> " + e.getClass().getSimpleName());
            System.out.println("instanceof 可提前判断 -> " + (first instanceof String));
        }

        section("null-cast-ok");
        Object nothing = null;
        String text = (String) nothing;
        System.out.println("null 强转不抛异常 -> " + text);

        section("catch-as-runtime-exception");
        try {
            throw new ClassCastException("手工构造");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getMessage());
        }
    }
}
