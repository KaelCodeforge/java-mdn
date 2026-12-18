import java.io.FilePermission;
import java.security.Permission;

/** SecurityManager 类页示例：继承并覆写 checkPermission，观察一次文件读取与删除检查。 */
public class SecurityManagerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-custom-policy");
        SecurityManager policy = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                if (permission instanceof FilePermission && permission.getActions().contains("delete")) {
                    throw new SecurityException("禁止删除：" + permission.getName());
                }
                System.out.println("允许 -> " + permission);
            }
        };
        policy.checkRead("notes.txt");
        try {
            policy.checkDelete("notes.txt");
        } catch (SecurityException ex) {
            System.out.println("被拒绝 -> " + ex.getMessage());
        }
        System.out.println("当前线程所属线程组 -> " + policy.getThreadGroup().getName());
        System.out.println("getSecurityContext() -> " + policy.getSecurityContext().getClass().getName());
        System.out.println("当前安装的 SecurityManager -> " + System.getSecurityManager());
    }
}
