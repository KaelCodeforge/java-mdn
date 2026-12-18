import java.io.FileDescriptor;
import java.lang.reflect.Member;
import java.net.InetAddress;
import java.security.Permission;
import java.security.Security;

/** SecurityManager 各个 check 方法的默认行为：它们把操作翻译成对应的 Permission
 *  再交给 checkPermission；示例用匿名子类覆写 checkPermission 记录收到的权限。 */
public class SecurityManagerChecks {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("SecurityManager-construct");
        SecurityManager constructed = new SecurityManager();
        System.out.println("new SecurityManager() -> " + (constructed instanceof SecurityManager));
        System.out.println("System.getSecurityManager() -> " + System.getSecurityManager());

        section("SecurityManager-construct-hook");
        SecurityManager hooked = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        hooked.checkExit(0);
        hooked.checkCreateClassLoader();

        section("checkAccept-basic");
        SecurityManager acceptSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        acceptSm.checkAccept("example.com", 8080);
        acceptSm.checkAccept("::1", 8080);

        section("checkAccept-exception");
        SecurityManager acceptExSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        try {
            acceptExSm.checkAccept(null, 8080);
        } catch (NullPointerException ex) {
            System.out.println("host 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkAccess-thread");
        SecurityManager threadSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        threadSm.checkAccess(Thread.currentThread());
        System.out.println("普通线程（非系统线程组）检查通过，未请求权限");
        ThreadGroup threadRoot = Thread.currentThread().getThreadGroup();
        while (threadRoot.getParent() != null) {
            threadRoot = threadRoot.getParent();
        }
        Thread systemThread = new Thread(threadRoot, "probe");
        threadSm.checkAccess(systemThread);
        try {
            threadSm.checkAccess((Thread) null);
        } catch (NullPointerException ex) {
            System.out.println("thread 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkAccess-threadgroup");
        SecurityManager groupSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        ThreadGroup childGroup = new ThreadGroup("child");
        groupSm.checkAccess(childGroup);
        System.out.println("普通线程组（非系统线程组）检查通过，未请求权限");
        ThreadGroup rootGroup = Thread.currentThread().getThreadGroup();
        while (rootGroup.getParent() != null) {
            rootGroup = rootGroup.getParent();
        }
        groupSm.checkAccess(rootGroup);
        try {
            groupSm.checkAccess((ThreadGroup) null);
        } catch (NullPointerException ex) {
            System.out.println("group 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkAwtEventQueueAccess-basic");
        SecurityManager awtSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        awtSm.checkAwtEventQueueAccess();

        section("checkConnect-basic");
        SecurityManager connectSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        connectSm.checkConnect("example.com", 80);
        connectSm.checkConnect("example.com", -1);
        try {
            connectSm.checkConnect(null, 80);
        } catch (NullPointerException ex) {
            System.out.println("host 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkConnect-context");
        SecurityManager connectCtxSm = new SecurityManager();
        try {
            connectCtxSm.checkConnect("example.com", 80, new Object());
        } catch (SecurityException ex) {
            System.out.println("context 不是 AccessControlContext -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        Object context = connectCtxSm.getSecurityContext();
        System.out.println("getSecurityContext() 返回 -> " + context.getClass().getName());
        try {
            connectCtxSm.checkConnect("example.com", 80, context);
        } catch (SecurityException ex) {
            System.out.println("按 context 检查 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkCreateClassLoader-basic");
        SecurityManager classLoaderSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        classLoaderSm.checkCreateClassLoader();

        section("checkDelete-basic");
        SecurityManager deleteSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        deleteSm.checkDelete("a.txt");
        try {
            deleteSm.checkDelete(null);
        } catch (NullPointerException ex) {
            System.out.println("file 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkExec-basic");
        SecurityManager execSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        execSm.checkExec("/bin/ls");
        execSm.checkExec("ls");
        try {
            execSm.checkExec(null);
        } catch (NullPointerException ex) {
            System.out.println("cmd 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkExit-basic");
        SecurityManager exitSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        exitSm.checkExit(0);
        exitSm.checkExit(1);

        section("checkLink-basic");
        SecurityManager linkSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        linkSm.checkLink("foo");
        try {
            linkSm.checkLink(null);
        } catch (NullPointerException ex) {
            System.out.println("lib 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkListen-basic");
        SecurityManager listenSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        listenSm.checkListen(8080);

        section("checkMemberAccess-basic");
        SecurityManager memberSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        memberSm.checkMemberAccess(String.class, Member.PUBLIC);
        System.out.println("PUBLIC 成员默认放行，未请求权限");
        memberSm.checkMemberAccess(String.class, Member.DECLARED);
        try {
            memberSm.checkMemberAccess(null, Member.PUBLIC);
        } catch (NullPointerException ex) {
            System.out.println("clazz 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkMulticast-basic");
        SecurityManager multicastSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        InetAddress multicastAddress = InetAddress.getByName("224.0.0.1");
        multicastSm.checkMulticast(multicastAddress);
        multicastSm.checkMulticast(multicastAddress, (byte) 1);
        try {
            multicastSm.checkMulticast(null);
        } catch (NullPointerException ex) {
            System.out.println("maddr 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkPackageAccess-basic");
        SecurityManager pkgSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        pkgSm.checkPackageAccess("java.lang");
        System.out.println("java.lang 不在受限包列表里，未请求权限");
        pkgSm.checkPackageAccess("sun.misc");
        try {
            pkgSm.checkPackageAccess(null);
        } catch (NullPointerException ex) {
            System.out.println("pkg 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        System.out.println("package.access 第一项 -> " + Security.getProperty("package.access").split(",")[0]);

        section("checkPackageDefinition-basic");
        SecurityManager defSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        defSm.checkPackageDefinition("com.example");
        System.out.println("com.example 不在受限包列表里，未请求权限");
        defSm.checkPackageDefinition("sun.misc");
        try {
            defSm.checkPackageDefinition(null);
        } catch (NullPointerException ex) {
            System.out.println("pkg 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkPermission-default");
        SecurityManager defaultSm = new SecurityManager();
        try {
            defaultSm.checkPermission(new RuntimePermission("demo.permission"));
        } catch (SecurityException ex) {
            System.out.println("默认实现检查未授权权限 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            defaultSm.checkPermission(null);
        } catch (NullPointerException ex) {
            System.out.println("permission 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkPermission-hook");
        SecurityManager hookSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("子类拦截到 -> " + permission.getClass().getSimpleName() + " " + permission);
            }
        };
        hookSm.checkPermission(new RuntimePermission("demo.permission"));
        hookSm.checkPermission(new java.util.PropertyPermission("demo.key", "read"));

        section("checkPermission-context");
        SecurityManager permCtxSm = new SecurityManager();
        try {
            permCtxSm.checkPermission(new RuntimePermission("demo.permission"), new Object());
        } catch (SecurityException ex) {
            System.out.println("context 不是 AccessControlContext -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        Object savedContext = permCtxSm.getSecurityContext();
        try {
            permCtxSm.checkPermission(new RuntimePermission("demo.permission"), savedContext);
        } catch (SecurityException ex) {
            System.out.println("按保存的 context 检查 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkPrintJobAccess-basic");
        SecurityManager printSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        printSm.checkPrintJobAccess();

        section("checkPropertiesAccess-basic");
        SecurityManager propsSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        propsSm.checkPropertiesAccess();

        section("checkPropertyAccess-basic");
        SecurityManager propSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        propSm.checkPropertyAccess("java.version");
        try {
            propSm.checkPropertyAccess("");
        } catch (IllegalArgumentException ex) {
            System.out.println("key 为空串 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            propSm.checkPropertyAccess(null);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkRead-fileDescriptor");
        SecurityManager fdSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        fdSm.checkRead(new FileDescriptor());
        try {
            fdSm.checkRead((FileDescriptor) null);
        } catch (NullPointerException ex) {
            System.out.println("fd 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkRead-string");
        SecurityManager readSm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        readSm.checkRead("a.txt");
        try {
            readSm.checkRead((String) null);
        } catch (NullPointerException ex) {
            System.out.println("file 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkRead-string-context");
        SecurityManager readCtxSm = new SecurityManager();
        try {
            readCtxSm.checkRead("a.txt", new Object());
        } catch (SecurityException ex) {
            System.out.println("context 不是 AccessControlContext -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        Object readContext = readCtxSm.getSecurityContext();
        try {
            readCtxSm.checkRead("a.txt", readContext);
        } catch (SecurityException ex) {
            System.out.println("按保存的 context 检查 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkSecurityAccess-basic");
        SecurityManager securitySm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        securitySm.checkSecurityAccess("getPolicy");
        try {
            securitySm.checkSecurityAccess("");
        } catch (IllegalArgumentException ex) {
            System.out.println("target 为空串 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            securitySm.checkSecurityAccess(null);
        } catch (NullPointerException ex) {
            System.out.println("target 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("checkSetFactory-basic");
        SecurityManager factorySm = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                System.out.println("checkPermission 收到 -> " + permission);
            }
        };
        factorySm.checkSetFactory();
    }
}
