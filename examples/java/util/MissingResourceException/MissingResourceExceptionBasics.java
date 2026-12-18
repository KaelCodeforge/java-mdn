import java.util.ListResourceBundle;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/** MissingResourceException 的成员示例：构造、getClassName、getKey 与真实触发 */
public class MissingResourceExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 一个最小的资源包：只含 hello 一个键 */
    public static class DemoBundle extends ListResourceBundle {
        protected Object[][] getContents() {
            return new Object[][] { {"hello", "你好"} };
        }
    }

    public static void main(String[] args) {
        section("MissingResourceException-class");
        try {
            ResourceBundle.getBundle("no.such.Bundle", Locale.US);
        } catch (MissingResourceException ex) {
            System.out.println("找不到资源包抛: " + ex.getClass().getName());
            System.out.println("消息: " + ex.getMessage());
            System.out.println("getClassName(): " + ex.getClassName() + "，getKey(): [" + ex.getKey() + "]");
            System.out.println("是 RuntimeException 子类（非受检）: " + (ex instanceof RuntimeException));
        }
        try {
            new DemoBundle().getString("missing");
        } catch (MissingResourceException ex) {
            System.out.println("缺少键抛: " + ex.getMessage());
            System.out.println("getClassName(): " + ex.getClassName() + "，getKey(): " + ex.getKey());
        }

        section("MissingResourceException-ctor");
        MissingResourceException ctorEx = new MissingResourceException("找不到资源", "com.example.Messages", "greeting");
        System.out.println("getMessage(): " + ctorEx.getMessage());
        System.out.println("getClassName(): " + ctorEx.getClassName());
        System.out.println("getKey(): " + ctorEx.getKey());
        MissingResourceException nullEx = new MissingResourceException(null, null, null);
        System.out.println("三个参数都为 null 时不抛异常: message=" + nullEx.getMessage() + "，className=" + nullEx.getClassName() + "，key=" + nullEx.getKey());

        section("getClassName");
        String className = new String("com.example.Messages");
        MissingResourceException classEx = new MissingResourceException("找不到资源", className, "greeting");
        System.out.println("getClassName(): " + classEx.getClassName());
        System.out.println("返回构造时传入的同一个字符串引用: " + (classEx.getClassName() == className));
        try {
            ResourceBundle.getBundle("no.such.Bundle", Locale.US);
        } catch (MissingResourceException ex) {
            System.out.println("真实异常的 getClassName(): " + ex.getClassName());
        }

        section("getKey");
        String key = new String("greeting");
        MissingResourceException keyEx = new MissingResourceException("找不到资源", "com.example.Messages", key);
        System.out.println("getKey(): " + keyEx.getKey());
        System.out.println("返回构造时传入的同一个字符串引用: " + (keyEx.getKey() == key));
        try {
            new DemoBundle().getString("missing");
        } catch (MissingResourceException ex) {
            System.out.println("真实异常的 getKey(): " + ex.getKey());
        }
    }
}
