import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * UnsupportedClassVersionError 类页示例。
 */
public class UnsupportedClassVersionErrorJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class RawLoader extends ClassLoader {
        Class<?> define(String name, byte[] bytes) {
            return defineClass(name, bytes, 0, bytes.length);
        }
    }

    static byte[] readOwnBytes() throws IOException {
        InputStream in = UnsupportedClassVersionErrorJob106.class
                .getResourceAsStream("UnsupportedClassVersionErrorJob106.class");
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        in.close();
        return out.toByteArray();
    }

    public static void main(String[] args) throws Exception {
        section("defineClass-newer-major");
        byte[] bytes = readOwnBytes();
        bytes[6] = (byte) 0;
        bytes[7] = (byte) 100;
        try {
            new RawLoader().define("com.example.TooNew", bytes);
        } catch (UnsupportedClassVersionError e) {
            System.out.println("class 版本高于当前虚拟机 -> " + e.getClass().getName());
            System.out.println("是 ClassFormatError -> " + (e instanceof ClassFormatError));
            System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
            System.out.println("消息 -> " + e.getMessage());
        }

        section("hierarchy");
        UnsupportedClassVersionError manual = new UnsupportedClassVersionError("类文件版本不受支持");
        System.out.println("getMessage() -> " + manual.getMessage());
        Object asObject = manual;
        System.out.println("是 Exception -> " + (asObject instanceof Exception));
        System.out.println("是 Error -> " + (manual instanceof Error));

        section("throw-and-catch");
        try {
            throw new UnsupportedClassVersionError("无法读取该版本的 class 文件");
        } catch (ClassFormatError e) {
            System.out.println("按 ClassFormatError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
