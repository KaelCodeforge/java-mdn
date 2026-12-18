// @require-jdk 17
import java.io.InputStream;

public class ModuleJob051Resources {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("getResourceAsStream");
        Module base = Object.class.getModule();
        Module unnamed = ModuleJob051Resources.class.getModule();
        InputStream objectClass = base.getResourceAsStream("java/lang/Object.class");
        System.out.println("读取 java.base 的 Object.class 非空: " + (objectClass != null));
        int first = objectClass.read();
        objectClass.close();
        System.out.println("前导斜杠会被去掉: " + (base.getResourceAsStream("/java/lang/Object.class") != null));
        System.out.println("资源不存在返回 null: " + base.getResourceAsStream("no/such/File.txt"));
        System.out.println("未开放包（java.util）里的资源被封装，调用方拿到 null: "
                + base.getResourceAsStream("java/util/currency.data"));
        System.out.println("META-INF 不是合法包名，资源不被封装: "
                + (base.getResourceAsStream("META-INF/services/java.nio.file.spi.FileSystemProvider") != null));
        InputStream self = unnamed.getResourceAsStream("ModuleJob051Resources.class");
        System.out.println("未命名模块能读自己的类文件: " + (self != null));
        self.close();
        System.out.println("未命名模块资源不存在返回 null: " + unnamed.getResourceAsStream("no/such/File.txt"));
        System.out.println("第一个字节大于 0: " + (first > 0));
        try {
            base.getResourceAsStream(null);
        } catch (NullPointerException e) {
            System.out.println("getResourceAsStream(null): " + e.getClass().getSimpleName());
        }
    }
}
