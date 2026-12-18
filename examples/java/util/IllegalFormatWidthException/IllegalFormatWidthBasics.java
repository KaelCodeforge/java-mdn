import java.util.IllegalFormatWidthException;

/** IllegalFormatWidthException 的成员示例：构造、getWidth、getMessage 与真实触发 */
public class IllegalFormatWidthBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("IllegalFormatWidthException-class");
        try {
            String.format("%10n");
        } catch (IllegalFormatWidthException ex) {
            System.out.println("String.format(\"%10n\") 抛: " + ex.getClass().getName());
            System.out.println("width=" + ex.getWidth() + "，message=" + ex.getMessage());
        }
        try {
            String.format("%2147483648d", 1);
        } catch (IllegalFormatWidthException ex) {
            System.out.println("溢出宽度解析为 " + ex.getWidth() + "，message=" + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatWidthException(10) instanceof RuntimeException));

        section("IllegalFormatWidthException-ctor");
        IllegalFormatWidthException ctorEx = new IllegalFormatWidthException(10);
        System.out.println("构造后读取 width=" + ctorEx.getWidth());
        System.out.println("getMessage(): " + ctorEx.getMessage());
        IllegalFormatWidthException negativeEx = new IllegalFormatWidthException(-3);
        System.out.println("构造器不校验取值，new(-3).getWidth()=" + negativeEx.getWidth());
        System.out.println("new(-3).getMessage()=" + negativeEx.getMessage());

        section("getWidth");
        System.out.println("new(0).getWidth(): " + new IllegalFormatWidthException(0).getWidth());
        System.out.println("new(25).getWidth(): " + new IllegalFormatWidthException(25).getWidth());
        try {
            String.format("%10n");
        } catch (IllegalFormatWidthException ex) {
            System.out.println("真实异常的 getWidth(): " + ex.getWidth());
        }

        section("getMessage");
        System.out.println(new IllegalFormatWidthException(8).getMessage());
        System.out.println("消息就是十进制的宽度值: " + new IllegalFormatWidthException(25).getMessage().equals("25"));
        try {
            String.format("%10n");
        } catch (IllegalFormatWidthException ex) {
            System.out.println("抛出时的 getMessage(): " + ex.getMessage());
        }
    }
}
