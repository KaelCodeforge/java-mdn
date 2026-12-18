import java.security.BasicPermission;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.Permissions;

/**
 * RuntimePermission 类页示例。
 */
public class RuntimePermissionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("construct-and-name");
        RuntimePermission p = new RuntimePermission("exitVM.*");
        System.out.println("getName() -> " + p.getName());
        System.out.println("getActions() -> [" + p.getActions() + "]");
        System.out.println("是 BasicPermission -> " + (p instanceof BasicPermission));
        System.out.println("是 Permission -> " + (p instanceof Permission));
        System.out.println("implies(exitVM.0) -> " + p.implies(new RuntimePermission("exitVM.0")));
        System.out.println("implies(setSecurityManager) -> "
                + p.implies(new RuntimePermission("setSecurityManager")));

        section("exit-vm-equivalence");
        RuntimePermission exitVM = new RuntimePermission("exitVM");
        System.out.println("exitVM.implies(exitVM.1) -> "
                + exitVM.implies(new RuntimePermission("exitVM.1")));
        System.out.println("exitVM.implies(exitVM.*) -> "
                + exitVM.implies(new RuntimePermission("exitVM.*")));
        System.out.println("exitVM.*.implies(exitVM) -> "
                + new RuntimePermission("exitVM.*").implies(exitVM));

        section("wildcard-rules");
        RuntimePermission all = new RuntimePermission("*");
        System.out.println("* implies setSecurityManager -> "
                + all.implies(new RuntimePermission("setSecurityManager")));
        System.out.println("* implies loadLibrary.* -> "
                + all.implies(new RuntimePermission("loadLibrary.*")));
        RuntimePermission lib = new RuntimePermission("loadLibrary.*");
        System.out.println("loadLibrary.* implies loadLibrary.net -> "
                + lib.implies(new RuntimePermission("loadLibrary.net")));
        System.out.println("loadLibrary.* implies loadLibrary -> "
                + lib.implies(new RuntimePermission("loadLibrary")));
        RuntimePermission noLeading = new RuntimePermission("*loadLibrary");
        System.out.println("*loadLibrary implies loadLibrary -> "
                + noLeading.implies(new RuntimePermission("loadLibrary")));

        section("equals-and-hash");
        RuntimePermission a = new RuntimePermission("setIO");
        RuntimePermission b = new RuntimePermission("setIO", null);
        System.out.println("同名 equals -> " + a.equals(b));
        System.out.println("哈希相同 -> " + (a.hashCode() == b.hashCode()));
        System.out.println("不同名 equals -> " + a.equals(new RuntimePermission("modifyThread")));
        System.out.println("implies 自身 -> " + a.implies(new RuntimePermission("setIO")));
        System.out.println("implies(null) -> " + a.implies(null));

        section("permission-collection");
        PermissionCollection perms = new Permissions();
        perms.add(new RuntimePermission("setFactory"));
        perms.add(new RuntimePermission("exitVM.*"));
        System.out.println("集合 implies setFactory -> " + perms.implies(new RuntimePermission("setFactory")));
        System.out.println("集合 implies exitVM.0 -> " + perms.implies(new RuntimePermission("exitVM.0")));
        System.out.println("集合 implies setIO -> " + perms.implies(new RuntimePermission("setIO")));

        section("invalid-names");
        try {
            new RuntimePermission(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null -> NullPointerException");
        }
        try {
            new RuntimePermission("");
        } catch (IllegalArgumentException e) {
            System.out.println("name 为空串 -> IllegalArgumentException");
        }
    }
}
