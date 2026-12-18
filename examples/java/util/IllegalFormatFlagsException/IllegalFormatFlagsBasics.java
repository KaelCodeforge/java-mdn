import java.util.IllegalFormatFlagsException;

/** IllegalFormatFlagsException 的成员示例：构造、getFlags、getMessage 与真实触发 */
public class IllegalFormatFlagsBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("IllegalFormatFlagsException-class");
        try {
            String.format("%+ d", 1);
        } catch (IllegalFormatFlagsException ex) {
            System.out.println("String.format(\"%+ d\", 1) 抛: " + ex.getClass().getName());
            System.out.println("flags=" + ex.getFlags() + "，message=" + ex.getMessage());
        }
        try {
            String.format("%-05d", 1);
        } catch (IllegalFormatFlagsException ex) {
            System.out.println("'-' 与 '0' 同用 flags=" + ex.getFlags() + "，message=" + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatFlagsException("+ ") instanceof RuntimeException));

        section("IllegalFormatFlagsException-ctor");
        IllegalFormatFlagsException ctorEx = new IllegalFormatFlagsException("+ ");
        System.out.println("构造后读取 flags=" + ctorEx.getFlags());
        System.out.println("getMessage(): " + ctorEx.getMessage());
        try {
            new IllegalFormatFlagsException(null);
        } catch (NullPointerException npe) {
            System.out.println("flags 为 null 抛: " + npe.getClass().getSimpleName());
        }

        section("getFlags");
        String flags = "-0";
        IllegalFormatFlagsException flagsEx = new IllegalFormatFlagsException(flags);
        System.out.println("new(\"-0\").getFlags(): " + flagsEx.getFlags());
        System.out.println("返回构造时传入的同一个字符串引用: " + (flagsEx.getFlags() == flags));
        try {
            String.format("%-n");
        } catch (IllegalFormatFlagsException ex) {
            System.out.println("真实异常的 getFlags(): " + ex.getFlags());
        }

        section("getMessage");
        System.out.println(new IllegalFormatFlagsException("+ ").getMessage());
        System.out.println(new IllegalFormatFlagsException("-0").getMessage());
        try {
            String.format("%+ d", 1);
        } catch (IllegalFormatFlagsException ex) {
            System.out.println("抛出时的 getMessage(): " + ex.getMessage());
        }
    }
}
