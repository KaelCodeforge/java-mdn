import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.util.Enumeration;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

/** PropertyResourceBundle 的成员示例：构造器、getKeys、handleGetObject、handleKeySet */
public class PropertyResourceBundleBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 暴露受保护的 handleKeySet，并挂上一个父资源包 */
    static class ChildBundle extends PropertyResourceBundle {
        ChildBundle(Reader reader, ResourceBundle parent) throws IOException {
            super(reader);
            setParent(parent);
        }

        Set<String> handleKeySetPublic() {
            return handleKeySet();
        }
    }

    static TreeSet<String> sortedKeys(Enumeration<String> e) {
        TreeSet<String> keys = new TreeSet<String>();
        while (e.hasMoreElements()) {
            keys.add(e.nextElement());
        }
        return keys;
    }

    public static void main(String[] args) throws Exception {
        section("class-demo");
        PropertyResourceBundle bundle = new PropertyResourceBundle(new StringReader("greeting=Hello\nuser=world\n"));
        System.out.println("greeting -> " + bundle.getString("greeting"));
        System.out.println("user -> " + bundle.getString("user"));
        System.out.println("getObject 的值类型 -> " + bundle.getObject("greeting").getClass().getSimpleName());
        System.out.println("不存在的键 -> " + bundle.handleGetObject("missing"));

        section("constructors-inputstream");
        InputStream in = new ByteArrayInputStream("title=Java Reference\nanswer=42\n".getBytes("ISO-8859-1"));
        PropertyResourceBundle fromStream = new PropertyResourceBundle(in);
        System.out.println("InputStream 读取 title -> " + fromStream.getString("title"));
        InputStream escaped = new ByteArrayInputStream("cn=\\u4e2d\\u6587\n".getBytes("ISO-8859-1"));
        System.out.println("ISO-8859-1 中转义读取 cn -> " + new PropertyResourceBundle(escaped).getString("cn"));
        try {
            new PropertyResourceBundle((InputStream) null);
        } catch (NullPointerException e) {
            System.out.println("null InputStream -> " + e.getClass().getSimpleName());
        }
        try {
            new PropertyResourceBundle(new ByteArrayInputStream("bad=\\uZZZZ\n".getBytes("ISO-8859-1")));
        } catch (IllegalArgumentException e) {
            System.out.println("非法 Unicode 转义 -> " + e.getClass().getSimpleName());
        }

        section("constructors-reader");
        PropertyResourceBundle fromReader = new PropertyResourceBundle(new StringReader("cn=中文\ngreet=你好\n"));
        System.out.println("Reader 直接读取中文 cn -> " + fromReader.getString("cn"));
        System.out.println("Reader 读取 greet -> " + fromReader.getString("greet"));
        try {
            new PropertyResourceBundle((Reader) null);
        } catch (NullPointerException e) {
            System.out.println("null Reader -> " + e.getClass().getSimpleName());
        }

        section("get-keys");
        ResourceBundle parent = new PropertyResourceBundle(new StringReader("shared=from-parent\nonlyParent=p\n"));
        ChildBundle child = new ChildBundle(new StringReader("shared=from-child\nonlyChild=c\n"), parent);
        System.out.println("子包 getKeys（含父包）: " + sortedKeys(child.getKeys()));
        PropertyResourceBundle alone = new PropertyResourceBundle(new StringReader("k1=v1\nk2=v2\n"));
        System.out.println("单独资源包的 getKeys: " + sortedKeys(alone.getKeys()));

        section("handle-get-object");
        PropertyResourceBundle objBundle = new PropertyResourceBundle(new StringReader("k1=v1\nk2=42\n"));
        System.out.println("存在的键 k1 -> " + objBundle.handleGetObject("k1"));
        System.out.println("存在的键 k2 -> " + objBundle.handleGetObject("k2"));
        System.out.println("不存在的键 -> " + objBundle.handleGetObject("nope"));
        try {
            objBundle.handleGetObject(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }

        section("handle-key-set");
        ResourceBundle keyParent = new PropertyResourceBundle(new StringReader("shared=from-parent\nonlyParent=p\n"));
        ChildBundle keyChild = new ChildBundle(new StringReader("shared=from-child\nonlyChild=c\n"), keyParent);
        System.out.println("子包自己的键: " + new TreeSet<String>(keyChild.handleKeySetPublic()));
        System.out.println("父包的键不在其中: " + keyChild.handleKeySetPublic().contains("onlyParent"));
    }
}
