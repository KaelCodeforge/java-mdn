import java.util.IllegalFormatException;
import java.util.MissingFormatWidthException;

/** MissingFormatWidthException 的成员示例：构造、getFormatSpecifier、getMessage 与真实触发 */
public class MissingFormatWidthExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("MissingFormatWidthException-class");
        try {
            String.format("%-d", 5);
        } catch (MissingFormatWidthException ex) {
            System.out.println("String.format(\"%-d\", 5) 抛: " + ex.getClass().getName());
            System.out.println("getFormatSpecifier: " + ex.getFormatSpecifier());
            System.out.println("getMessage: " + ex.getMessage());
        }
        try {
            String.format("%0d", 5);
        } catch (MissingFormatWidthException ex) {
            System.out.println("String.format(\"%0d\", 5) 抛: " + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new MissingFormatWidthException("%-d") instanceof RuntimeException));
        System.out.println("是 IllegalFormatException 子类: " + (new MissingFormatWidthException("%-d") instanceof IllegalFormatException));

        section("MissingFormatWidthException-ctor");
        String specifier = new String("%-d");
        MissingFormatWidthException ctorEx = new MissingFormatWidthException(specifier);
        System.out.println("构造后 getFormatSpecifier(): " + ctorEx.getFormatSpecifier());
        System.out.println("构造后 getMessage(): " + ctorEx.getMessage());
        try {
            new MissingFormatWidthException(null);
        } catch (NullPointerException npe) {
            System.out.println("格式说明符为 null 抛: " + npe.getClass().getSimpleName() + "，消息: " + npe.getMessage());
        }

        section("getFormatSpecifier");
        System.out.println("new(\"%-d\").getFormatSpecifier(): " + new MissingFormatWidthException("%-d").getFormatSpecifier());
        System.out.println("new(\"%0d\").getFormatSpecifier(): " + new MissingFormatWidthException("%0d").getFormatSpecifier());
        try {
            String.format("%-s", "abc");
        } catch (MissingFormatWidthException ex) {
            System.out.println("真实异常的 getFormatSpecifier(): [" + ex.getFormatSpecifier() + "]");
        }

        section("getMessage");
        MissingFormatWidthException msgEx = new MissingFormatWidthException("%-5d");
        System.out.println("getMessage(): " + msgEx.getMessage());
        System.out.println("getMessage 与 getFormatSpecifier 相同: " + (msgEx.getMessage() == msgEx.getFormatSpecifier()));
        try {
            String.format("%-b", true);
        } catch (MissingFormatWidthException ex) {
            System.out.println("真实异常的 getMessage(): " + ex.getMessage());
        }
    }
}
