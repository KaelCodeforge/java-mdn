import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.security.Permission;
import java.util.Properties;

public class SystemJob039 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("setOut-basic");
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outBuffer = new ByteArrayOutputStream();
        PrintStream capturedOut = new PrintStream(outBuffer, true, "UTF-8");
        System.setOut(capturedOut);
        PrintStream redirectedOut = System.out;
        redirectedOut.println("这一行写进了替换后的标准输出");
        System.setOut(originalOut);
        System.out.println("替换流收到的内容 -> " + outBuffer.toString("UTF-8").trim());
        System.out.println("恢复后 System.out 是原来的流 -> " + (System.out == originalOut));

        section("setErr-basic");
        PrintStream originalErr = System.err;
        ByteArrayOutputStream errBuffer = new ByteArrayOutputStream();
        PrintStream capturedErr = new PrintStream(errBuffer, true, "UTF-8");
        System.setErr(capturedErr);
        PrintStream redirectedErr = System.err;
        redirectedErr.println("这一行写进了替换后的标准错误");
        System.setErr(originalErr);
        System.out.println("替换的错误流收到的内容 -> " + errBuffer.toString("UTF-8").trim());
        System.out.println("恢复后 System.err 是原来的流 -> " + (System.err == originalErr));

        section("setIn-basic");
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream("hello from setIn\nsecond line\n".getBytes("UTF-8")));
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        String firstLine = reader.readLine();
        String secondLine = reader.readLine();
        System.setIn(originalIn);
        System.out.println("替换输入流读到的第一行 -> " + firstLine);
        System.out.println("替换输入流读到的第二行 -> " + secondLine);
        System.out.println("恢复后 System.in 是原来的流 -> " + (System.in == originalIn));

        section("setProperties-basic");
        Properties originalProps = System.getProperties();
        Properties customProps = new Properties();
        customProps.setProperty("demo.greeting", "hello");
        System.setProperties(customProps);
        System.out.println("新属性表里的 demo.greeting -> " + System.getProperty("demo.greeting"));
        System.out.println("新属性表里没有 java.version -> " + System.getProperty("java.version"));
        System.setProperties(null);
        System.out.println("setProperties(null) 后系统属性重新初始化，java.version 不为 null -> " + (System.getProperty("java.version") != null));
        System.setProperties(originalProps);
        System.out.println("恢复后 demo.greeting -> " + System.getProperty("demo.greeting"));
        System.out.println("恢复后 java.version 不为 null -> " + (System.getProperty("java.version") != null));

        section("setProperty-basic");
        String key = "java-mdn.job039.demo";
        System.clearProperty(key);
        String firstPrevious = System.setProperty(key, "first");
        System.out.println("首次写入返回旧值 -> " + firstPrevious);
        String secondPrevious = System.setProperty(key, "second");
        System.out.println("再次写入返回旧值 -> " + secondPrevious);
        System.out.println("getProperty 读到 -> " + System.getProperty(key));
        System.clearProperty(key);
        System.out.println("清理后 getProperty -> " + System.getProperty(key));

        section("setProperty-exception");
        try {
            System.setProperty("java-mdn.job039.demo", null);
        } catch (NullPointerException e) {
            System.out.println("value 为 null -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            System.setProperty(null, "value");
        } catch (NullPointerException e) {
            System.out.println("key 为 null -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            System.setProperty("", "value");
        } catch (IllegalArgumentException e) {
            System.out.println("key 为空串 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("setSecurityManager-basic");
        System.out.println("初始 SecurityManager -> " + System.getSecurityManager());
        System.setSecurityManager(null);
        System.out.println("没有管理器时设 null 后 -> " + System.getSecurityManager());
        final boolean[] deny = {true};
        SecurityManager strict = new SecurityManager() {
            @Override
            public void checkPermission(Permission perm) {
                if (deny[0] && "setSecurityManager".equals(perm.getName())) {
                    throw new SecurityException("拒绝替换安全管理器");
                }
            }

            @Override
            public void checkPermission(Permission perm, Object context) {
                checkPermission(perm);
            }
        };
        System.setSecurityManager(strict);
        System.out.println("安装后 getSecurityManager() == strict -> " + (System.getSecurityManager() == strict));
        try {
            System.setSecurityManager(null);
        } catch (SecurityException e) {
            System.out.println("已有管理器拒绝替换 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        deny[0] = false;
        System.setSecurityManager(null);
        System.out.println("允许替换后卸载 -> " + System.getSecurityManager());
    }
}
