import java.util.MissingFormatArgumentException;

/** MissingFormatArgumentException 的成员示例：构造、getFormatSpecifier、getMessage 与真实触发 */
public class MissingFormatArgumentBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("MissingFormatArgumentException-class");
        try {
            String.format("%s %s", "a");
        } catch (MissingFormatArgumentException ex) {
            System.out.println("String.format(\"%s %s\", \"a\") 抛: " + ex.getClass().getName());
            System.out.println("formatSpecifier=" + ex.getFormatSpecifier() + "，message=" + ex.getMessage());
        }
        try {
            String.format("%2$s", "a");
        } catch (MissingFormatArgumentException ex) {
            System.out.println("参数索引越界 formatSpecifier=" + ex.getFormatSpecifier() + "，message=" + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new MissingFormatArgumentException("%s") instanceof RuntimeException));

        section("MissingFormatArgumentException-ctor");
        MissingFormatArgumentException ctorEx = new MissingFormatArgumentException("%d");
        System.out.println("构造后读取 formatSpecifier=" + ctorEx.getFormatSpecifier());
        System.out.println("getMessage(): " + ctorEx.getMessage());
        try {
            new MissingFormatArgumentException(null);
        } catch (NullPointerException npe) {
            System.out.println("formatSpecifier 为 null 抛: " + npe.getClass().getSimpleName());
        }

        section("getFormatSpecifier");
        String spec = "%2$s";
        MissingFormatArgumentException specEx = new MissingFormatArgumentException(spec);
        System.out.println("new(\"%2$s\").getFormatSpecifier(): " + specEx.getFormatSpecifier());
        System.out.println("返回构造时传入的同一个字符串引用: " + (specEx.getFormatSpecifier() == spec));
        try {
            String.format("%d %s", 1);
        } catch (MissingFormatArgumentException ex) {
            System.out.println("真实异常的 getFormatSpecifier(): " + ex.getFormatSpecifier());
        }

        section("getMessage");
        System.out.println(new MissingFormatArgumentException("%s").getMessage());
        System.out.println(new MissingFormatArgumentException("%2$s").getMessage());
        try {
            String.format("%s %s", "a");
        } catch (MissingFormatArgumentException ex) {
            System.out.println("抛出时的 getMessage(): " + ex.getMessage());
        }
    }
}
