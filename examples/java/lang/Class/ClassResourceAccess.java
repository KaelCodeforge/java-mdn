import java.io.InputStream;
import java.net.URL;
import java.security.ProtectionDomain;

public class ClassResourceAccess {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("getPackage");
        Package stringPkg = String.class.getPackage();
        System.out.println("String 所在包：" + stringPkg.getName());
        System.out.println("基本类型没有包：" + int.class.getPackage());
        System.out.println("数组类型没有包：" + String[].class.getPackage());
        System.out.println("默认包里的类没有包对象：" + ClassResourceAccess.class.getPackage());

        section("getProtectionDomain");
        ProtectionDomain boot = String.class.getProtectionDomain();
        System.out.println("String 的 ProtectionDomain 非空：" + (boot != null));
        System.out.println("返回类型：" + boot.getClass().getSimpleName());
        ProtectionDomain own = ClassResourceAccess.class.getProtectionDomain();
        System.out.println("应用类的 ProtectionDomain 非空：" + (own != null) + "，代码源非空：" + (own.getCodeSource() != null));

        section("getSigners");
        System.out.println("未签名的应用类返回：" + ClassResourceAccess.class.getSigners());
        System.out.println("基本类型返回：" + int.class.getSigners());
        System.out.println("void 返回：" + void.class.getSigners());
        System.out.println("数组类型返回：" + String[].class.getSigners());

        section("getResource-relative");
        URL self = ClassResourceAccess.class.getResource("ClassResourceAccess.class");
        System.out.println("同目录的相对名找到自身 class 文件：" + (self != null));
        System.out.println("路径以文件名结尾：" + self.getPath().endsWith("ClassResourceAccess.class"));
        System.out.println("协议：" + self.getProtocol());

        section("getResource-absolute");
        URL stringClass = ClassResourceAccess.class.getResource("/java/lang/String.class");
        System.out.println("以 / 开头从类路径根开始找：" + (stringClass != null));
        System.out.println("String.class.getResource(\"String.class\") 指向同一个文件："
                + stringClass.getPath().equals(String.class.getResource("String.class").getPath()));
        System.out.println("找不到返回 null：" + ClassResourceAccess.class.getResource("no-such-resource.txt"));
        System.out.println("根路径下找不到也返回 null：" + ClassResourceAccess.class.getResource("/no/such/resource.txt"));

        section("getResourceAsStream-read");
        InputStream in = ClassResourceAccess.class.getResourceAsStream("ClassResourceAccess.class");
        try {
            int magic = in.read();
            System.out.println("首字节是 class 文件魔数 0xCA：" + (magic == 0xCA) + "（十进制 " + magic + "）");
            System.out.println("还能继续读到后续字节：" + (in.read() != -1));
        } finally {
            in.close();
        }

        section("getResourceAsStream-edge");
        InputStream system = String.class.getResourceAsStream("String.class");
        try {
            System.out.println("系统类和它的同目录资源可读：" + (system != null && system.read() != -1));
        } finally {
            if (system != null) {
                system.close();
            }
        }
        System.out.println("找不到返回 null：" + ClassResourceAccess.class.getResourceAsStream("no-such-resource.txt"));
        try {
            ClassResourceAccess.class.getResourceAsStream(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null：" + e.getClass().getSimpleName());
        }
    }
}
