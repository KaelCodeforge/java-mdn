import java.util.Enumeration;
import java.util.ListResourceBundle;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

/** ListResourceBundle 的成员示例：getContents、getKeys、handleGetObject、handleKeySet */
public class ListResourceBundleBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 英文资源包：键值对直接写在 getContents 返回的二维数组里 */
    public static class Messages extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] {
                    {"greeting", "Hello"},
                    {"ok", "OK"},
                    {"answer", Integer.valueOf(42)},
                    {"onlyInBase", "base"}
            };
        }

        /** 受保护的 handleKeySet：只能从子类或同包代码调用 */
        Set<String> ownKeys() {
            return handleKeySet();
        }

        /** 受保护的 setParent：把父包挂到本包上 */
        void attach(ResourceBundle p) {
            setParent(p);
        }
    }

    /** 法语资源包：只覆盖一部分键，其余键从父包沿链查找 */
    public static class Messages_fr extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] {
                    {"greeting", "Bonjour"}
            };
        }

        void attach(ResourceBundle p) {
            setParent(p);
        }

        /** 暴露受保护的 handleKeySet 给示例调用 */
        Set<String> ownKeys() {
            return handleKeySet();
        }
    }

    /** 键值对里值为 null 的资源包：首次访问加载时会抛异常 */
    public static class NullValueBundle extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] {
                    {"bad", null}
            };
        }
    }

    public static void main(String[] args) {
        section("class-demo");
        Messages demo = new Messages();
        System.out.println("greeting -> " + demo.getString("greeting"));
        System.out.println("answer -> " + demo.getObject("answer"));
        System.out.println("ok -> " + demo.getString("ok"));

        section("constructor-basic");
        Messages created = new Messages();
        System.out.println("隐式调用 super() 构造的资源包可用 -> " + created.getString("greeting"));
        ResourceBundle anonymous = new ListResourceBundle() {
            protected Object[][] getContents() {
                return new Object[][] {{"only", "one"}};
            }
        };
        System.out.println("匿名子类 -> " + anonymous.getString("only"));

        section("getContents-basic");
        Messages m = new Messages();
        Object[][] contents = m.getContents();
        System.out.println("条目数 -> " + contents.length);
        for (Object[] pair : contents) {
            System.out.println("键 " + pair[0] + " -> " + pair[1] + "（" + pair[1].getClass().getSimpleName() + "）");
        }

        section("getKeys-basic");
        Messages base = new Messages();
        Messages_fr fr = new Messages_fr();
        Set<String> before = new TreeSet<String>();
        Enumeration<String> beforeKeys = fr.getKeys();
        while (beforeKeys.hasMoreElements()) {
            before.add(beforeKeys.nextElement());
        }
        System.out.println("未挂父包时的键 -> " + before);
        fr.attach(base);
        Set<String> keys = new TreeSet<String>();
        Enumeration<String> e = fr.getKeys();
        while (e.hasMoreElements()) {
            keys.add(e.nextElement());
        }
        System.out.println("挂上父包后的键 -> " + keys);
        System.out.println("父包的 onlyInBase 也被枚举到 -> " + keys.contains("onlyInBase"));

        section("handleGetObject-basic");
        Messages raw = new Messages();
        System.out.println("存在的键 greeting -> " + raw.handleGetObject("greeting"));
        System.out.println("非字符串值 answer -> " + raw.handleGetObject("answer"));
        System.out.println("不存在的键 -> " + raw.handleGetObject("missing"));
        try {
            raw.handleGetObject(null);
        } catch (NullPointerException ex) {
            System.out.println("键为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            new NullValueBundle().getString("bad");
        } catch (NullPointerException ex) {
            System.out.println("contents 里有 null 值 -> " + ex.getClass().getSimpleName());
        }

        section("handleKeySet-basic");
        Messages parent = new Messages();
        Messages_fr child = new Messages_fr();
        child.attach(parent);
        System.out.println("子包 handleKeySet 只含本包键 -> " + child.ownKeys());
        System.out.println("不含父包的 answer -> " + !child.ownKeys().contains("answer"));
        System.out.println("父包 handleKeySet -> " + new TreeSet<String>(parent.ownKeys()));
        System.out.println("直接取子包缺失的键走父包 -> " + child.getObject("answer"));
    }
}
