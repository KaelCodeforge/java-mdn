import java.security.PermissionCollection;
import java.util.PropertyPermission;

/**
 * PropertyPermission 成员示例：构造、equals、getActions、hashCode、implies、newPermissionCollection。
 */
public class PropertyPermissionJob083 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void secClassOverview() {
        section("class-overview");
        PropertyPermission read = new PropertyPermission("java.home", "read");
        PropertyPermission both = new PropertyPermission("java.*", "read,write");
        System.out.println("read 权限: " + read.getName() + " -> " + read.getActions());
        System.out.println("通配符权限: " + both.getName() + " -> " + both.getActions());
        System.out.println("通配符蕴含具体属性: " + both.implies(read));
    }

    static void secConstructor() {
        section("PropertyPermission-constructor");
        PropertyPermission read = new PropertyPermission("java.home", "read");
        System.out.println("name=" + read.getName() + ", actions=" + read.getActions());
        PropertyPermission rw = new PropertyPermission("os.name", "READ, Write");
        System.out.println("大小写与顺序无关: " + rw.getActions());
        PropertyPermission wildcard = new PropertyPermission("java.*", "read,write");
        System.out.println("通配符名字: " + wildcard.getName() + " -> " + wildcard.getActions());
    }

    static void secConstructorErrors() {
        section("PropertyPermission-constructor-errors");
        try {
            new PropertyPermission(null, "read");
        } catch (NullPointerException e) {
            System.out.println("name 为 null: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new PropertyPermission("", "read");
        } catch (IllegalArgumentException e) {
            System.out.println("name 为空: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new PropertyPermission("java.home", "execute");
        } catch (IllegalArgumentException e) {
            System.out.println("actions 非法: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new PropertyPermission("java.home", "");
        } catch (IllegalArgumentException e) {
            System.out.println("actions 为空: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    static void secEquals() {
        section("equals-basic");
        PropertyPermission a = new PropertyPermission("java.home", "read");
        PropertyPermission b = new PropertyPermission("java.home", "READ");
        PropertyPermission c = new PropertyPermission("java.home", "read,write");
        PropertyPermission d = new PropertyPermission("user.home", "read");
        System.out.println("同类同权限: " + a.equals(b));
        System.out.println("动作不同: " + a.equals(c));
        System.out.println("名字不同: " + a.equals(d));
        System.out.println("与自身: " + a.equals(a));
        System.out.println("与 null: " + a.equals(null));
        System.out.println("与不同类: " + a.equals("java.home"));
        PropertyPermission order1 = new PropertyPermission("os.name", "read,write");
        PropertyPermission order2 = new PropertyPermission("os.name", "write,read");
        System.out.println("动作顺序不同但集合相同: " + order1.equals(order2));
    }

    static void secGetActions() {
        section("getActions-canonical");
        PropertyPermission write = new PropertyPermission("user.name", "write");
        System.out.println("只写: " + write.getActions());
        PropertyPermission read = new PropertyPermission("user.name", "read");
        System.out.println("只读: " + read.getActions());
        PropertyPermission both = new PropertyPermission("user.name", "write,read");
        System.out.println("读写: " + both.getActions());
        PropertyPermission upper = new PropertyPermission("user.name", "WRITE,READ");
        System.out.println("大写输入: " + upper.getActions());
    }

    static void secHashCode() {
        section("hashCode-name");
        PropertyPermission r = new PropertyPermission("java.home", "read");
        PropertyPermission w = new PropertyPermission("java.home", "write");
        System.out.println("hashCode 等于 getName().hashCode(): " + (r.hashCode() == "java.home".hashCode()));
        System.out.println("同名不同动作哈希相同: " + (r.hashCode() == w.hashCode()));
        System.out.println("但 equals 为 false: " + r.equals(w));
    }

    static void secImpliesActions() {
        section("implies-actions");
        PropertyPermission rw = new PropertyPermission("java.home", "read,write");
        PropertyPermission r = new PropertyPermission("java.home", "read");
        PropertyPermission w = new PropertyPermission("java.home", "write");
        System.out.println("read,write 蕴含 read: " + rw.implies(r));
        System.out.println("read 不蕴含 write: " + r.implies(w));
        System.out.println("read 蕴含 read: " + r.implies(r));
        System.out.println("非 PropertyPermission 返回 false: " + rw.implies(new RuntimePermission("exitVM")));
    }

    static void secImpliesWildcard() {
        section("implies-wildcard");
        PropertyPermission all = new PropertyPermission("*", "read");
        PropertyPermission javaWildcard = new PropertyPermission("java.*", "read");
        PropertyPermission javaHome = new PropertyPermission("java.home", "read");
        PropertyPermission javaUtil = new PropertyPermission("java.util.*", "read");
        PropertyPermission javaxHome = new PropertyPermission("javax.home", "read");
        System.out.println("\"*\" 蕴含 java.home: " + all.implies(javaHome));
        System.out.println("\"java.*\" 蕴含 java.home: " + javaWildcard.implies(javaHome));
        System.out.println("\"java.*\" 蕴含 java.util.*: " + javaWildcard.implies(javaUtil));
        System.out.println("\"java.*\" 不蕴含 javax.home: " + javaWildcard.implies(javaxHome));
        System.out.println("\"java.home\" 不蕴含通配符 \"java.*\": " + javaHome.implies(javaWildcard));
        System.out.println("\"java.*\" 不蕴含 \"java\": " + javaWildcard.implies(new PropertyPermission("java", "read")));
    }

    static void secNewPermissionCollection() {
        section("newPermissionCollection-basic");
        PropertyPermission source = new PropertyPermission("java.*", "read,write");
        PermissionCollection collection = source.newPermissionCollection();
        System.out.println("集合类型: " + collection.getClass().getSimpleName());
        PropertyPermission javaHomeRead = new PropertyPermission("java.home", "read");
        collection.add(javaHomeRead);
        System.out.println("加入后 implies(java.home read): " + collection.implies(javaHomeRead));
        System.out.println("未加入的 user.home: " + collection.implies(new PropertyPermission("user.home", "read")));
        PermissionCollection another = source.newPermissionCollection();
        System.out.println("每次返回新实例: " + (another != collection));
    }

    public static void main(String[] args) {
        secClassOverview();
        secConstructor();
        secConstructorErrors();
        secEquals();
        secGetActions();
        secHashCode();
        secImpliesActions();
        secImpliesWildcard();
        secNewPermissionCollection();
    }
}
