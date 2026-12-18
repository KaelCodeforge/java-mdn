/**
 * RuntimePermission 的构造器示例。
 */
public class RuntimePermissionConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-name");
        RuntimePermission p = new RuntimePermission("exitVM.*");
        System.out.println("getName() -> " + p.getName());
        System.out.println("getActions() -> [" + p.getActions() + "]");
        System.out.println("implies(exitVM.0) -> " + p.implies(new RuntimePermission("exitVM.0")));

        section("constructors-name-actions");
        RuntimePermission q = new RuntimePermission("setFactory", null);
        System.out.println("getName() -> " + q.getName());
        System.out.println("getActions() -> [" + q.getActions() + "]");
        System.out.println("与单参构造器相等 -> " + q.equals(new RuntimePermission("setFactory")));
        System.out.println("implies(setFactory) -> " + q.implies(new RuntimePermission("setFactory")));

        section("constructors-null-name");
        try {
            new RuntimePermission(null);
        } catch (NullPointerException e) {
            System.out.println("单参构造器 name 为 null -> NullPointerException");
        }
        try {
            new RuntimePermission(null, null);
        } catch (NullPointerException e) {
            System.out.println("双参构造器 name 为 null -> NullPointerException");
        }

        section("constructors-empty-name");
        try {
            new RuntimePermission("");
        } catch (IllegalArgumentException e) {
            System.out.println("单参构造器 name 为空 -> IllegalArgumentException");
        }
        try {
            new RuntimePermission("", null);
        } catch (IllegalArgumentException e) {
            System.out.println("双参构造器 name 为空 -> IllegalArgumentException");
        }

        section("constructors-wildcard");
        RuntimePermission wildcard = new RuntimePermission("accessClassInPackage.sun.*");
        System.out.println("getName() -> " + wildcard.getName());
        System.out.println("implies(accessClassInPackage.sun.misc) -> "
                + wildcard.implies(new RuntimePermission("accessClassInPackage.sun.misc")));
        System.out.println("implies(accessClassInPackage.sun) -> "
                + wildcard.implies(new RuntimePermission("accessClassInPackage.sun")));
    }
}
