/**
 * ClassFormatError 类页示例。
 */
public class ClassFormatErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class BrokenLoader extends ClassLoader {
        Class<?> define(String name, byte[] bytes) {
            return defineClass(name, bytes, 0, bytes.length);
        }
    }

    public static void main(String[] args) {
        section("defineClass-bad-magic");
        try {
            new BrokenLoader().define("com.example.Broken", new byte[] {1, 2, 3, 4});
        } catch (ClassFormatError e) {
            System.out.println("非法字节进入 defineClass -> " + e.getClass().getName());
            System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
        }

        section("defineClass-truncated");
        try {
            new BrokenLoader().define("com.example.Truncated",
                    new byte[] {(byte) 0xCA, (byte) 0xFE, (byte) 0xBA, (byte) 0xBE});
        } catch (ClassFormatError e) {
            System.out.println("只有魔数 -> " + e.getClass().getSimpleName());
            System.out.println("是 Error -> " + (e instanceof Error));
        }

        section("throw-and-catch");
        try {
            throw new ClassFormatError("class 文件格式非法");
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
