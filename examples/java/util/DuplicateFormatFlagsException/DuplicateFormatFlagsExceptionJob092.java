import java.util.DuplicateFormatFlagsException;
import java.util.IllegalFormatException;

/**
 * DuplicateFormatFlagsException 示例：类页概览、构造器、getFlags、getMessage。
 */
public class DuplicateFormatFlagsExceptionJob092 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        secClassOverview();
        secConstructor();
        secConstructorNull();
        secGetFlags();
        secGetFlagsFromFormatter();
        secGetMessage();
        secGetMessageFromFormatter();
    }

    static void secClassOverview() {
        section("DuplicateFormatFlagsException-class-overview");
        try {
            String.format("%--5d", 7);
        } catch (DuplicateFormatFlagsException e) {
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("getFlags() = " + e.getFlags());
            System.out.println("getMessage() = " + e.getMessage());
            System.out.println("是 IllegalFormatException: " + (e instanceof IllegalFormatException));
            System.out.println("是 IllegalArgumentException: " + (e instanceof IllegalArgumentException));
        }
    }

    static void secConstructor() {
        section("DuplicateFormatFlagsException-constructor");
        DuplicateFormatFlagsException e = new DuplicateFormatFlagsException("+-");
        System.out.println("flags = " + e.getFlags());
        System.out.println("message = " + e.getMessage());
        System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
    }

    static void secConstructorNull() {
        section("DuplicateFormatFlagsException-constructor-null");
        try {
            new DuplicateFormatFlagsException(null);
        } catch (NullPointerException e) {
            System.out.println("传入 null -> " + e.getClass().getSimpleName() + "，消息为 " + e.getMessage());
        }
    }

    static void secGetFlags() {
        section("getFlags-basic");
        String raw = new String("-+");
        DuplicateFormatFlagsException e = new DuplicateFormatFlagsException(raw);
        String flags = e.getFlags();
        System.out.println("getFlags() = " + flags);
        System.out.println("值与构造参数相同: " + flags.equals(raw));
        System.out.println("返回的就是构造时传入的字符串对象: " + (flags == raw));
    }

    static void secGetFlagsFromFormatter() {
        section("getFlags-from-formatter");
        try {
            String.format("%00d", 5);
        } catch (DuplicateFormatFlagsException ex) {
            System.out.println("重复标志 '0' -> getFlags() = " + ex.getFlags());
        }
        try {
            String.format("%##s", "x");
        } catch (DuplicateFormatFlagsException ex) {
            System.out.println("重复标志 '#' -> getFlags() = " + ex.getFlags());
        }
    }

    static void secGetMessage() {
        section("getMessage-basic");
        DuplicateFormatFlagsException e = new DuplicateFormatFlagsException("-#");
        System.out.println(e.getMessage());
        DuplicateFormatFlagsException empty = new DuplicateFormatFlagsException("");
        System.out.println(empty.getMessage());
        System.out.println("两次读取内容一致: " + e.getMessage().equals(e.getMessage()));
    }

    static void secGetMessageFromFormatter() {
        section("getMessage-from-formatter");
        try {
            String.format("%++d", 3);
        } catch (DuplicateFormatFlagsException ex) {
            System.out.println("重复标志 '+' -> " + ex.getMessage());
        }
    }
}
