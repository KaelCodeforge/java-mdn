import java.util.FormatFlagsConversionMismatchException;
import java.util.IllegalFormatException;

/** FormatFlagsConversionMismatchException 的成员示例：构造、getFlags、getConversion、getMessage 与真实触发 */
public class FormatFlagsBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("FormatFlagsConversionMismatchException-class");
        try {
            String.format("%+s", "abc");
        } catch (FormatFlagsConversionMismatchException ex) {
            System.out.println("String.format(\"%+s\", \"abc\") 抛: " + ex.getClass().getName());
            System.out.println("getFlags: " + ex.getFlags() + "，getConversion: " + ex.getConversion());
            System.out.println("getMessage: " + ex.getMessage());
        }
        try {
            String.format("%#d", 42);
        } catch (FormatFlagsConversionMismatchException ex) {
            System.out.println("String.format(\"%#d\", 42) 抛: " + ex.getMessage());
        }
        FormatFlagsConversionMismatchException sample = new FormatFlagsConversionMismatchException("#", 'd');
        System.out.println("是 RuntimeException 子类（非受检）: " + (sample instanceof RuntimeException));
        System.out.println("是 IllegalFormatException 子类: " + (sample instanceof IllegalFormatException));

        section("FormatFlagsConversionMismatchException-ctor");
        String flags = new String("+");
        FormatFlagsConversionMismatchException ctorEx = new FormatFlagsConversionMismatchException(flags, 's');
        System.out.println("构造后读取 flags=" + ctorEx.getFlags() + "，conversion=" + ctorEx.getConversion());
        System.out.println("getMessage(): " + ctorEx.getMessage());
        try {
            new FormatFlagsConversionMismatchException(null, 's');
        } catch (NullPointerException npe) {
            System.out.println("标志为 null 抛: " + npe.getClass().getSimpleName());
        }

        section("getFlags");
        String flagText = new String("+");
        FormatFlagsConversionMismatchException flagsEx = new FormatFlagsConversionMismatchException(flagText, 's');
        System.out.println("getFlags(): [" + flagsEx.getFlags() + "]");
        System.out.println("返回构造时传入的同一个字符串引用: " + (flagsEx.getFlags() == flagText));
        try {
            String.format("%0s", "abc");
        } catch (FormatFlagsConversionMismatchException ex) {
            System.out.println("真实异常的 getFlags: [" + ex.getFlags() + "]，getMessage: " + ex.getMessage());
        }

        section("getConversion");
        System.out.println("new('+', 's').getConversion(): " + new FormatFlagsConversionMismatchException("+", 's').getConversion());
        System.out.println("new('#', 'd').getConversion(): " + new FormatFlagsConversionMismatchException("#", 'd').getConversion());
        System.out.println("new(' ', 'x').getConversion(): " + new FormatFlagsConversionMismatchException(" ", 'x').getConversion());
        try {
            String.format("%#d", 42);
        } catch (FormatFlagsConversionMismatchException ex) {
            System.out.println("真实异常的 getConversion(): " + ex.getConversion());
        }

        section("getMessage");
        FormatFlagsConversionMismatchException msgEx = new FormatFlagsConversionMismatchException("#", 'd');
        System.out.println("getMessage(): " + msgEx.getMessage());
        System.out.println("格式固定为 Conversion = <转换符>, Flags = <标志>: " + msgEx.getMessage().equals("Conversion = d, Flags = #"));
        FormatFlagsConversionMismatchException msgSpace = new FormatFlagsConversionMismatchException(" ", 'x');
        System.out.println("空格标志的消息: [" + msgSpace.getMessage() + "]");
        try {
            String.format("%+s", "abc");
        } catch (FormatFlagsConversionMismatchException ex) {
            System.out.println("抛出时的 getMessage(): " + ex.getMessage());
        }
    }
}
