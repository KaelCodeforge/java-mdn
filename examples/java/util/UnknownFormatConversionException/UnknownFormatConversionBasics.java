import java.util.IllegalFormatException;
import java.util.UnknownFormatConversionException;

/** UnknownFormatConversionException 的成员示例：构造、getConversion、getMessage 与真实触发 */
public class UnknownFormatConversionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("UnknownFormatConversionException-class");
        try {
            String.format("%q", "x");
        } catch (UnknownFormatConversionException ex) {
            System.out.println("String.format(\"%q\", \"x\") 抛: " + ex.getClass().getName());
            System.out.println("getConversion: " + ex.getConversion());
            System.out.println("getMessage: " + ex.getMessage());
        }
        try {
            String.format("%5");
        } catch (UnknownFormatConversionException ex) {
            System.out.println("String.format(\"%5\") 抛: " + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new UnknownFormatConversionException("q") instanceof RuntimeException));
        System.out.println("是 IllegalFormatException 子类: " + (new UnknownFormatConversionException("q") instanceof IllegalFormatException));

        section("UnknownFormatConversionException-ctor");
        String conversion = new String("q");
        UnknownFormatConversionException ctorEx = new UnknownFormatConversionException(conversion);
        System.out.println("构造后 getConversion(): " + ctorEx.getConversion());
        System.out.println("构造后 getMessage(): " + ctorEx.getMessage());
        try {
            new UnknownFormatConversionException(null);
        } catch (NullPointerException npe) {
            System.out.println("转换符为 null 抛: " + npe.getClass().getSimpleName() + "，消息: " + npe.getMessage());
        }

        section("getConversion");
        String convText = new String("%");
        UnknownFormatConversionException convEx = new UnknownFormatConversionException(convText);
        System.out.println("getConversion(): " + convEx.getConversion());
        System.out.println("返回构造时传入的同一个字符串引用: " + (convEx.getConversion() == convText));
        try {
            String.format("%q", "x");
        } catch (UnknownFormatConversionException ex) {
            System.out.println("真实异常的 getConversion(): " + ex.getConversion());
        }

        section("getMessage");
        System.out.println("new(\"q\").getMessage(): " + new UnknownFormatConversionException("q").getMessage());
        System.out.println("new(\"%\").getMessage(): " + new UnknownFormatConversionException("%").getMessage());
        System.out.println("消息格式固定为 Conversion = '<转换符>': " + new UnknownFormatConversionException("q").getMessage().equals("Conversion = 'q'"));
        try {
            String.format("%tq", new java.util.Date(0));
        } catch (UnknownFormatConversionException ex) {
            System.out.println("日期时间后缀非法时的 getMessage(): " + ex.getMessage());
        }
    }
}
