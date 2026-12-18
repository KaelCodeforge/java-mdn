import java.util.IllegalFormatException;
import java.util.UnknownFormatFlagsException;

/** UnknownFormatFlagsException 的成员示例：构造、getFlags、getMessage */
public class UnknownFormatFlagsBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("UnknownFormatFlagsException-class");
        UnknownFormatFlagsException sample = new UnknownFormatFlagsException("!");
        System.out.println("异常类: " + sample.getClass().getName());
        System.out.println("getFlags: [" + sample.getFlags() + "]，getMessage: " + sample.getMessage());
        System.out.println("是 RuntimeException 子类（非受检）: " + (sample instanceof RuntimeException));
        System.out.println("是 IllegalFormatException 子类: " + (sample instanceof IllegalFormatException));

        section("UnknownFormatFlagsException-ctor");
        String flags = new String("!?");
        UnknownFormatFlagsException ctorEx = new UnknownFormatFlagsException(flags);
        System.out.println("构造后 getFlags(): [" + ctorEx.getFlags() + "]");
        System.out.println("构造后 getMessage(): " + ctorEx.getMessage());
        try {
            new UnknownFormatFlagsException(null);
        } catch (NullPointerException npe) {
            System.out.println("标志为 null 抛: " + npe.getClass().getSimpleName() + "，消息: " + npe.getMessage());
        }

        section("getFlags");
        String flagText = new String("?");
        UnknownFormatFlagsException flagsEx = new UnknownFormatFlagsException(flagText);
        System.out.println("getFlags(): [" + flagsEx.getFlags() + "]");
        System.out.println("返回构造时传入的同一个字符串引用: " + (flagsEx.getFlags() == flagText));
        UnknownFormatFlagsException multiEx = new UnknownFormatFlagsException("!+");
        System.out.println("多个标志时原样返回: " + multiEx.getFlags());

        section("getMessage");
        System.out.println("new(\"!\").getMessage(): " + new UnknownFormatFlagsException("!").getMessage());
        System.out.println("new(\"!?\").getMessage(): " + new UnknownFormatFlagsException("!?").getMessage());
        System.out.println("消息格式固定为 Flags = <标志>: " + new UnknownFormatFlagsException("!").getMessage().equals("Flags = !"));
        System.out.println("标志是空格时: [" + new UnknownFormatFlagsException(" ").getMessage() + "]");
    }
}
