import java.io.FileDescriptor;
import java.security.Permission;

/**
 * SecurityManager 的权限检查、调用栈查看与安全上下文接口。
 * 示例用子类 Probe 代替全局安装的 SecurityManager，便于观察默认实现调用了哪个权限、如何返回。
 */
public class SecurityManagerJob030 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Probe extends SecurityManager {
        String lastPermission;
        boolean observedInCheck;
        boolean denyClipboard;
        boolean denyTopLevelWindow;
        boolean denyWrite;
        String denyMessage;

        @Override
        public void checkPermission(Permission perm) {
            String actions = perm.getActions();
            lastPermission = perm.getClass().getSimpleName() + "(" + perm.getName()
                    + (actions.isEmpty() ? "" : ", " + actions) + ")";
            boolean previous = inCheck;
            inCheck = true;
            try {
                observedInCheck = getInCheck();
                if (denyClipboard && "accessClipboard".equals(perm.getName())) {
                    denyMessage = "拒绝 " + perm.getName();
                    throw new SecurityException(denyMessage);
                }
                if (denyTopLevelWindow && "showWindowWithoutWarningBanner".equals(perm.getName())) {
                    denyMessage = "拒绝 " + perm.getName();
                    throw new SecurityException(denyMessage);
                }
                if (denyWrite && (perm instanceof java.io.FilePermission
                        || "writeFileDescriptor".equals(perm.getName()))) {
                    denyMessage = "拒绝 " + perm.getName();
                    throw new SecurityException(denyMessage);
                }
            } finally {
                inCheck = previous;
            }
        }

        ClassLoader probeCurrentClassLoader() {
            return currentClassLoader();
        }

        Class<?> probeCurrentLoadedClass() {
            return currentLoadedClass();
        }

        int probeClassDepth(String name) {
            return classDepth(name);
        }

        int probeClassLoaderDepth() {
            return classLoaderDepth();
        }

        Class[] probeClassContext() {
            return getClassContext();
        }

        boolean probeInClass(String name) {
            return inClass(name);
        }

        boolean probeInClassLoader() {
            return inClassLoader();
        }

        void setInCheck(boolean value) {
            inCheck = value;
        }

        boolean readInCheck() {
            return inCheck;
        }
    }

    public static void main(String[] args) {
        section("checkWrite-fd");
        Probe pWriteFd = new Probe();
        pWriteFd.checkWrite(new FileDescriptor());
        System.out.println("checkWrite(FileDescriptor) 检查的权限: " + pWriteFd.lastPermission);

        section("checkWrite-file");
        Probe pWriteFile = new Probe();
        pWriteFile.checkWrite("/tmp/out.txt");
        System.out.println("checkWrite(String) 检查的权限: " + pWriteFile.lastPermission);

        section("checkWrite-denied");
        Probe denyWrite = new Probe();
        denyWrite.denyWrite = true;
        try {
            denyWrite.checkWrite("secret.txt");
        } catch (SecurityException e) {
            System.out.println("拒绝写入抛出: " + e.getMessage());
        }

        section("checkSystemClipboardAccess-allowed");
        Probe pClipAllow = new Probe();
        pClipAllow.checkSystemClipboardAccess();
        System.out.println("允许时正常返回，检查的权限: " + pClipAllow.lastPermission);

        section("checkSystemClipboardAccess-denied");
        Probe denyClip = new Probe();
        denyClip.denyClipboard = true;
        try {
            denyClip.checkSystemClipboardAccess();
        } catch (SecurityException e) {
            System.out.println("拒绝剪贴板访问抛出: " + e.getMessage());
        }

        section("checkTopLevelWindow-trusted");
        Probe pWindow = new Probe();
        Object window = new Object();
        System.out.println("放行时返回: " + pWindow.checkTopLevelWindow(window) + "，检查的权限: " + pWindow.lastPermission);

        section("checkTopLevelWindow-untrusted");
        Probe denyWindow = new Probe();
        denyWindow.denyTopLevelWindow = true;
        Object windowArg = new Object();
        System.out.println("拒绝时返回: " + denyWindow.checkTopLevelWindow(windowArg) + "，不向外抛异常");

        section("checkTopLevelWindow-null");
        try {
            new Probe().checkTopLevelWindow(null);
        } catch (NullPointerException e) {
            System.out.println("window 为 null: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("classDepth");
        Probe pDepth = new Probe();
        int selfDepth = pDepth.probeClassDepth(SecurityManagerJob030.class.getName());
        int missingDepth = pDepth.probeClassDepth("no.such.Example");
        System.out.println("classDepth(本类) >= 0: " + (selfDepth >= 0) + "，classDepth(不存在的类): " + missingDepth);
        System.out.println("classDepth(java.lang.String): " + pDepth.probeClassDepth("java.lang.String"));

        section("classLoaderDepth");
        Probe pLoaderDepth = new Probe();
        System.out.println("全部由系统类加载器加载时 classLoaderDepth(): " + pLoaderDepth.probeClassLoaderDepth());

        section("currentClassLoader");
        Probe pLoader = new Probe();
        System.out.println("全部由系统类加载器加载时 currentClassLoader(): " + pLoader.probeCurrentClassLoader());

        section("currentLoadedClass");
        Probe pLoaded = new Probe();
        System.out.println("全部由系统类加载器加载时 currentLoadedClass(): " + pLoaded.probeCurrentLoadedClass());

        section("getClassContext");
        Probe pContext = new Probe();
        Class[] stack = pContext.probeClassContext();
        boolean hasSelf = false;
        StringBuilder top = new StringBuilder();
        for (int i = 0; i < stack.length; i++) {
            if (stack[i] == SecurityManagerJob030.class) {
                hasSelf = true;
            }
            if (i < 3) {
                if (i > 0) {
                    top.append(", ");
                }
                top.append(stack[i].getName());
            }
        }
        System.out.println("栈深度 >= 2: " + (stack.length >= 2) + "，包含本类: " + hasSelf);
        System.out.println("前几帧: " + top);

        section("getInCheck");
        Probe fresh = new Probe();
        System.out.println("新建 Probe getInCheck(): " + fresh.getInCheck());
        fresh.setInCheck(true);
        System.out.println("inCheck 置为 true 后 getInCheck(): " + fresh.getInCheck());

        section("inCheck");
        Probe pField = new Probe();
        System.out.println("初始 inCheck: " + pField.readInCheck());
        pField.checkWrite("probe.txt");
        System.out.println("checkPermission 执行期间 getInCheck(): " + pField.observedInCheck + "，结束后 inCheck: " + pField.readInCheck());

        section("getSecurityContext");
        SecurityManager sm = new Probe();
        Object context = sm.getSecurityContext();
        System.out.println("返回对象: " + (context == null ? "null" : context.getClass().getName()));
        try {
            sm.checkPermission(new RuntimePermission("probe"), "不是 AccessControlContext");
        } catch (SecurityException e) {
            System.out.println("上下文不是 AccessControlContext 时抛: " + e.getClass().getSimpleName());
        }

        section("getThreadGroup");
        Probe pGroup = new Probe();
        System.out.println("默认与当前线程同组: " + (pGroup.getThreadGroup() == Thread.currentThread().getThreadGroup())
                + "，组名: " + pGroup.getThreadGroup().getName());

        section("getThreadGroup-override");
        final ThreadGroup custom = new ThreadGroup("自定义组");
        Probe customProbe = new Probe() {
            @Override
            public ThreadGroup getThreadGroup() {
                return custom;
            }
        };
        System.out.println("重写后返回的组名: " + customProbe.getThreadGroup().getName());

        section("inClass");
        Probe pInClass = new Probe();
        System.out.println("inClass(本类全名): " + pInClass.probeInClass(SecurityManagerJob030.class.getName()));
        System.out.println("inClass(不存在的类): " + pInClass.probeInClass("no.such.Example"));

        section("inClassLoader");
        Probe pInLoader = new Probe();
        System.out.println("inClassLoader(): " + pInLoader.probeInClassLoader() + "，currentClassLoader(): " + pInLoader.probeCurrentClassLoader());
    }
}
