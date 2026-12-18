import java.util.IllegalFormatPrecisionException;

/** IllegalFormatPrecisionException 的成员示例：构造、getPrecision、getMessage 与真实触发 */
public class IllegalFormatPrecisionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("IllegalFormatPrecisionException-class");
        try {
            String.format("%.2d", 1);
        } catch (IllegalFormatPrecisionException ex) {
            System.out.println("String.format(\"%.2d\", 1) 抛: " + ex.getClass().getName());
            System.out.println("precision=" + ex.getPrecision() + "，message=" + ex.getMessage());
        }
        try {
            String.format("%.2n");
        } catch (IllegalFormatPrecisionException ex) {
            System.out.println("%n 带精度抛 message=" + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatPrecisionException(2) instanceof RuntimeException));

        section("IllegalFormatPrecisionException-ctor");
        IllegalFormatPrecisionException ctorEx = new IllegalFormatPrecisionException(3);
        System.out.println("构造后读取 precision=" + ctorEx.getPrecision());
        System.out.println("getMessage(): " + ctorEx.getMessage());
        IllegalFormatPrecisionException negativeEx = new IllegalFormatPrecisionException(-2);
        System.out.println("构造器不校验取值，new(-2).getPrecision()=" + negativeEx.getPrecision());
        System.out.println("new(-2).getMessage()=" + negativeEx.getMessage());

        section("getPrecision");
        System.out.println("new(0).getPrecision(): " + new IllegalFormatPrecisionException(0).getPrecision());
        System.out.println("new(12).getPrecision(): " + new IllegalFormatPrecisionException(12).getPrecision());
        try {
            String.format("%.2c", 'c');
        } catch (IllegalFormatPrecisionException ex) {
            System.out.println("真实异常的 getPrecision(): " + ex.getPrecision());
        }

        section("getMessage");
        System.out.println(new IllegalFormatPrecisionException(5).getMessage());
        System.out.println("消息就是十进制的精度值: " + new IllegalFormatPrecisionException(12).getMessage().equals("12"));
        try {
            String.format("%.2d", 1);
        } catch (IllegalFormatPrecisionException ex) {
            System.out.println("抛出时的 getMessage(): " + ex.getMessage());
        }
    }
}
