import java.util.IllegalFormatCodePointException;
import java.util.IllegalFormatException;

/**
 * IllegalFormatCodePointException 示例：类页概览、构造器、getCodePoint、getMessage。
 */
public class IllegalFormatCodePointExceptionJob092 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        secClassOverview();
        secConstructor();
        secConstructorPreservesValue();
        secGetCodePoint();
        secGetCodePointFromFormatter();
        secGetMessage();
        secGetMessageFromFormatter();
    }

    static void secClassOverview() {
        section("IllegalFormatCodePointException-class-overview");
        System.out.println("合法码点 0x41: " + String.format("%c", 0x41));
        try {
            String.format("%c", 0x110000);
        } catch (IllegalFormatCodePointException e) {
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("getCodePoint() = " + e.getCodePoint());
            System.out.println("getMessage() = " + e.getMessage());
            System.out.println("是 IllegalFormatException: " + (e instanceof IllegalFormatException));
            System.out.println("是 IllegalArgumentException: " + (e instanceof IllegalArgumentException));
        }
        try {
            String.format("%c", -1);
        } catch (IllegalFormatCodePointException e) {
            System.out.println("负数码点 -> getCodePoint() = " + e.getCodePoint() + "，消息 " + e.getMessage());
        }
    }

    static void secConstructor() {
        section("IllegalFormatCodePointException-constructor");
        IllegalFormatCodePointException e = new IllegalFormatCodePointException(0x110000);
        System.out.println("codePoint = " + e.getCodePoint());
        System.out.println("message = " + e.getMessage());
        System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
    }

    static void secConstructorPreservesValue() {
        section("IllegalFormatCodePointException-constructor-preserves-value");
        IllegalFormatCodePointException negative = new IllegalFormatCodePointException(-1);
        IllegalFormatCodePointException surrogate = new IllegalFormatCodePointException(0xD800);
        System.out.println("构造器不校验，-1 原样保存: " + negative.getCodePoint());
        System.out.println("0xD800 也是 isValidCodePoint 认可的值，原样保存: " + surrogate.getCodePoint());
        try {
            String.format("%c", 0x110000);
        } catch (IllegalFormatCodePointException ex) {
            System.out.println("Formatter 内部用同样的构造器创建: " + ex.getCodePoint() + " -> " + ex.getMessage());
        }
    }

    static void secGetCodePoint() {
        section("getCodePoint-basic");
        IllegalFormatCodePointException e = new IllegalFormatCodePointException(0x110000);
        System.out.println("getCodePoint() = " + e.getCodePoint());
        System.out.println("十六进制 = 0x" + Integer.toHexString(e.getCodePoint()));
        System.out.println("与构造参数相等: " + (e.getCodePoint() == 0x110000));
    }

    static void secGetCodePointFromFormatter() {
        section("getCodePoint-from-formatter");
        try {
            String.format("%c", -5);
        } catch (IllegalFormatCodePointException e) {
            System.out.println("来自 %c 转换的非法码点: " + e.getCodePoint());
        }
        try {
            String.format("%c", (byte) -1);
        } catch (IllegalFormatCodePointException e) {
            System.out.println("byte 参数 -1 也被视为非法码点: " + e.getCodePoint());
        }
    }

    static void secGetMessage() {
        section("getMessage-basic");
        IllegalFormatCodePointException e = new IllegalFormatCodePointException(0x110000);
        System.out.println(e.getMessage());
        IllegalFormatCodePointException negative = new IllegalFormatCodePointException(-1);
        System.out.println(negative.getMessage());
        System.out.println("两次读取内容一致: " + e.getMessage().equals(e.getMessage()));
    }

    static void secGetMessageFromFormatter() {
        section("getMessage-from-formatter");
        try {
            String.format("%c", 0x110000);
        } catch (IllegalFormatCodePointException e) {
            System.out.println(e.getMessage());
        }
    }
}
