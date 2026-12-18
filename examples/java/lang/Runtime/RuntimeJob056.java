import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.Permission;

public class RuntimeJob056 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 让 checkPermission 全部放行、但拒绝 checkExit，用来观察 exit/halt/runFinalizersOnExit 的安全检查。 */
    static class BlockingSecurityManager extends SecurityManager {
        int lastExitStatus = Integer.MIN_VALUE;

        @Override
        public void checkPermission(Permission permission) {
        }

        @Override
        public void checkExit(int status) {
            lastExitStatus = status;
            throw new SecurityException("checkExit 拒绝退出: " + status);
        }
    }

    /** 正常退出，用于观察 shutdown hook 被自动执行。 */
    public static class HookChild {
        public static void main(String[] args) {
            Runtime.getRuntime().addShutdownHook(new Thread() {
                @Override
                public void run() {
                    System.out.println("shutdown hook 已执行");
                }
            });
            System.out.println("主流程结束");
        }
    }

    /** 调用 exit(status)：先执行 shutdown hook，再以指定状态码退出。 */
    public static class ExitChild {
        public static void main(String[] args) {
            final int status = Integer.parseInt(args[0]);
            Runtime.getRuntime().addShutdownHook(new Thread() {
                @Override
                public void run() {
                    System.out.println("shutdown hook 已执行");
                }
            });
            System.out.println("即将调用 exit(" + status + ")");
            System.out.flush();
            Runtime.getRuntime().exit(status);
        }
    }

    /** 调用 halt(status)：不执行 shutdown hook，直接以指定状态码退出。 */
    public static class HaltChild {
        public static void main(String[] args) {
            final int status = Integer.parseInt(args[0]);
            Runtime.getRuntime().addShutdownHook(new Thread() {
                @Override
                public void run() {
                    System.out.println("shutdown hook 已执行");
                }
            });
            System.out.println("即将调用 halt(" + status + ")");
            System.out.flush();
            Runtime.getRuntime().halt(status);
        }
    }

    static String readOutput(Process process) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            if (sb.length() > 0) {
                sb.append(" | ");
            }
            sb.append(line);
        }
        return sb.toString();
    }

    static void printChild(Process child) throws Exception {
        System.out.println("子进程输出 -> " + readOutput(child));
        System.out.println("子进程退出码 -> " + child.waitFor());
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        Runtime runtime = Runtime.getRuntime();
        System.out.println("getRuntime() 每次返回同一个实例 -> " + (runtime == Runtime.getRuntime()));
        System.out.println("运行时类型 -> " + runtime.getClass().getName());
        System.out.println("availableProcessors() >= 1 -> " + (runtime.availableProcessors() >= 1));
        System.out.println("freeMemory() 非负 -> " + (runtime.freeMemory() >= 0));
        System.out.println("totalMemory() 为正 -> " + (runtime.totalMemory() > 0));
        System.out.println("maxMemory() >= totalMemory() -> " + (runtime.maxMemory() >= runtime.totalMemory()));

        section("getRuntime-basic");
        Runtime first = Runtime.getRuntime();
        Runtime second = Runtime.getRuntime();
        System.out.println("两次调用是同一个对象 -> " + (first == second));
        System.out.println("返回对象是 Runtime 实例 -> " + (first instanceof Runtime));
        System.out.println("运行时类型 -> " + first.getClass().getName());

        section("availableProcessors-basic");
        int processors = Runtime.getRuntime().availableProcessors();
        System.out.println("availableProcessors() >= 1 -> " + (processors >= 1));

        section("freeMemory-basic");
        Runtime memRuntime = Runtime.getRuntime();
        long freeBefore = memRuntime.freeMemory();
        System.out.println("freeMemory() 非负 -> " + (freeBefore >= 0));
        System.out.println("freeMemory() <= totalMemory() -> " + (freeBefore <= memRuntime.totalMemory()));
        memRuntime.gc();
        long freeAfter = memRuntime.freeMemory();
        System.out.println("gc 后 freeMemory() 仍非负 -> " + (freeAfter >= 0));
        System.out.println("gc 后 freeMemory() <= totalMemory() -> " + (freeAfter <= memRuntime.totalMemory()));

        section("totalMemory-basic");
        Runtime totalRuntime = Runtime.getRuntime();
        long total = totalRuntime.totalMemory();
        System.out.println("totalMemory() > 0 -> " + (total > 0));
        System.out.println("totalMemory() <= maxMemory() -> " + (total <= totalRuntime.maxMemory()));
        System.out.println("已用内存（total - free）非负 -> " + (total - totalRuntime.freeMemory() >= 0));

        section("maxMemory-basic");
        Runtime maxRuntime = Runtime.getRuntime();
        long max = maxRuntime.maxMemory();
        System.out.println("maxMemory() > 0 -> " + (max > 0));
        System.out.println("maxMemory() >= totalMemory() -> " + (max >= maxRuntime.totalMemory()));

        section("gc-basic");
        Runtime gcRuntime = Runtime.getRuntime();
        byte[] garbage = new byte[1024 * 1024];
        garbage = null;
        gcRuntime.gc();
        System.out.println("调用 gc() 后 freeMemory() 非负 -> " + (gcRuntime.freeMemory() >= 0));
        System.out.println("gc() 没有返回值，调用后正常继续执行");

        section("exec-string");
        Runtime execRuntime = Runtime.getRuntime();
        Process echo = execRuntime.exec("/bin/echo hello Runtime");
        System.out.println("exec(String) 输出 -> " + readOutput(echo));
        System.out.println("退出码 -> " + echo.waitFor());

        section("exec-array");
        Process arrayEcho = Runtime.getRuntime().exec(new String[] {"/bin/echo", "alpha", "beta"});
        System.out.println("exec(String[]) 输出 -> " + readOutput(arrayEcho));
        System.out.println("退出码 -> " + arrayEcho.waitFor());

        section("exec-env");
        Process envEcho = Runtime.getRuntime().exec(
                new String[] {"/bin/sh", "-c", "echo $RUNTIME_JOB056"},
                new String[] {"RUNTIME_JOB056=from-exec"});
        System.out.println("子进程读到的环境变量 -> " + readOutput(envEcho));
        System.out.println("退出码 -> " + envEcho.waitFor());

        section("exec-directory");
        Process pwd = Runtime.getRuntime().exec(new String[] {"/bin/pwd"}, null, new File("/"));
        System.out.println("子进程工作目录 -> " + readOutput(pwd));
        System.out.println("退出码 -> " + pwd.waitFor());

        section("exec-errors");
        Runtime errorRuntime = Runtime.getRuntime();
        try {
            errorRuntime.exec((String) null);
        } catch (NullPointerException e) {
            System.out.println("command 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            errorRuntime.exec("");
        } catch (IllegalArgumentException e) {
            System.out.println("command 为空串 -> " + e.getClass().getSimpleName() + "：" + e.getMessage());
        }
        try {
            errorRuntime.exec(new String[0]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("commandArray 为空数组 -> " + e.getClass().getSimpleName());
        }
        try {
            errorRuntime.exec(new String[] {"/no/such/program-job056"});
        } catch (IOException e) {
            System.out.println("程序不存在 -> 抛出 IOException 或其子类 -> " + (e instanceof IOException));
        }
        try {
            errorRuntime.exec(new String[] {"/bin/echo", "x"}, new String[] {null});
        } catch (NullPointerException e) {
            System.out.println("environment 含 null 元素 -> " + e.getClass().getSimpleName());
        }

        section("exit-child");
        Process exitChild = new ProcessBuilder(
                System.getProperty("java.home") + "/bin/java",
                "-Dfile.encoding=UTF-8",
                "-cp", System.getProperty("java.class.path"),
                "RuntimeJob056$ExitChild", "3")
                .redirectErrorStream(true).start();
        printChild(exitChild);

        section("exit-security");
        Runtime exitRuntime = Runtime.getRuntime();
        BlockingSecurityManager exitManager = new BlockingSecurityManager();
        System.setSecurityManager(exitManager);
        try {
            exitRuntime.exit(0);
        } catch (SecurityException e) {
            System.out.println("安全管理器拒绝 exit(0) -> " + e.getMessage());
        } finally {
            System.setSecurityManager(null);
        }
        System.out.println("checkExit 收到的状态码 -> " + exitManager.lastExitStatus);

        section("halt-child");
        Process haltChild = new ProcessBuilder(
                System.getProperty("java.home") + "/bin/java",
                "-Dfile.encoding=UTF-8",
                "-cp", System.getProperty("java.class.path"),
                "RuntimeJob056$HaltChild", "5")
                .redirectErrorStream(true).start();
        printChild(haltChild);

        section("halt-security");
        Runtime haltRuntime = Runtime.getRuntime();
        BlockingSecurityManager haltManager = new BlockingSecurityManager();
        System.setSecurityManager(haltManager);
        try {
            haltRuntime.halt(9);
        } catch (SecurityException e) {
            System.out.println("安全管理器拒绝 halt(9) -> " + e.getMessage());
        } finally {
            System.setSecurityManager(null);
        }
        System.out.println("checkExit 收到的状态码 -> " + haltManager.lastExitStatus);

        section("addShutdownHook-register");
        Runtime hookRuntime = Runtime.getRuntime();
        Thread hook = new Thread("job056-hook");
        hookRuntime.addShutdownHook(hook);
        System.out.println("注册后立即注销 -> " + hookRuntime.removeShutdownHook(hook));
        System.out.println("再次注销同一个 hook -> " + hookRuntime.removeShutdownHook(hook));

        section("addShutdownHook-duplicate");
        Runtime dupRuntime = Runtime.getRuntime();
        Thread dupHook = new Thread();
        dupRuntime.addShutdownHook(dupHook);
        try {
            dupRuntime.addShutdownHook(dupHook);
        } catch (IllegalArgumentException e) {
            System.out.println("重复注册同一个 hook -> " + e.getClass().getSimpleName());
        } finally {
            dupRuntime.removeShutdownHook(dupHook);
        }

        section("addShutdownHook-child");
        Process hookChild = new ProcessBuilder(
                System.getProperty("java.home") + "/bin/java",
                "-Dfile.encoding=UTF-8",
                "-cp", System.getProperty("java.class.path"),
                "RuntimeJob056$HookChild")
                .redirectErrorStream(true).start();
        printChild(hookChild);

        section("removeShutdownHook-registered");
        Runtime removeRuntime = Runtime.getRuntime();
        Thread registered = new Thread();
        removeRuntime.addShutdownHook(registered);
        System.out.println("注销已注册的 hook -> " + removeRuntime.removeShutdownHook(registered));
        System.out.println("再次注销同一个 hook -> " + removeRuntime.removeShutdownHook(registered));

        section("removeShutdownHook-unregistered");
        Runtime unregRuntime = Runtime.getRuntime();
        Thread neverRegistered = new Thread();
        System.out.println("注销从未注册的 hook -> " + unregRuntime.removeShutdownHook(neverRegistered));

        section("runFinalization-basic");
        Runtime finRuntime = Runtime.getRuntime();
        finRuntime.runFinalization();
        System.out.println("runFinalization() 调用完成");
        System.out.println("调用后 freeMemory() 非负 -> " + (finRuntime.freeMemory() >= 0));

        section("runFinalizersOnExit-basic");
        Runtime.runFinalizersOnExit(false);
        System.out.println("runFinalizersOnExit(false) 调用完成，退出时终结保持关闭");
        BlockingSecurityManager finManager = new BlockingSecurityManager();
        System.setSecurityManager(finManager);
        try {
            Runtime.runFinalizersOnExit(true);
        } catch (SecurityException e) {
            System.out.println("安全管理器拒绝 -> " + e.getMessage());
        } finally {
            System.setSecurityManager(null);
        }
        System.out.println("checkExit 收到的状态码 -> " + finManager.lastExitStatus);

        section("traceInstructions-basic");
        Runtime traceRuntime = Runtime.getRuntime();
        traceRuntime.traceInstructions(false);
        System.out.println("traceInstructions(false) 调用完成：请求停止指令追踪");
        traceRuntime.traceInstructions(true);
        traceRuntime.traceInstructions(false);
        System.out.println("traceInstructions(true) 后再调用 false 关闭追踪");

        section("traceMethodCalls-basic");
        Runtime traceMethodRuntime = Runtime.getRuntime();
        traceMethodRuntime.traceMethodCalls(false);
        System.out.println("traceMethodCalls(false) 调用完成：请求停止方法调用追踪");
        traceMethodRuntime.traceMethodCalls(true);
        traceMethodRuntime.traceMethodCalls(false);
        System.out.println("traceMethodCalls(true) 后再调用 false 关闭追踪");

        section("load-relative");
        Runtime loadRuntime = Runtime.getRuntime();
        try {
            loadRuntime.load("lib/job056.so");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("相对路径 -> " + e.getClass().getSimpleName() + "：" + e.getMessage());
        }
        try {
            loadRuntime.load(null);
        } catch (NullPointerException e) {
            System.out.println("filename 为 null -> " + e.getClass().getSimpleName());
        }

        section("load-absolute-missing");
        try {
            Runtime.getRuntime().load("/no/such/dir/libjob056.so");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("绝对路径但库不存在 -> " + e.getClass().getSimpleName());
        }

        section("loadLibrary-invalid-name");
        Runtime libRuntime = Runtime.getRuntime();
        try {
            libRuntime.loadLibrary("lib/job056");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("库名含路径分隔符 -> " + e.getClass().getSimpleName() + "：" + e.getMessage());
        }
        try {
            libRuntime.loadLibrary(null);
        } catch (NullPointerException e) {
            System.out.println("libraryName 为 null -> " + e.getClass().getSimpleName());
        }

        section("loadLibrary-not-found");
        try {
            Runtime.getRuntime().loadLibrary("job056_no_such_library");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("系统库路径找不到 -> " + e.getClass().getSimpleName());
        }

        section("getLocalizedInputStream-basic");
        InputStream originalIn = new ByteArrayInputStream(new byte[] {65, 66, 67});
        InputStream localized = Runtime.getRuntime().getLocalizedInputStream(originalIn);
        System.out.println("返回的就是原流（身份相同） -> " + (localized == originalIn));
        System.out.println("读取第一个字节 -> " + (char) localized.read());

        section("getLocalizedOutputStream-basic");
        OutputStream originalOut = new ByteArrayOutputStream();
        OutputStream localizedOut = Runtime.getRuntime().getLocalizedOutputStream(originalOut);
        System.out.println("返回的就是原流（身份相同） -> " + (localizedOut == originalOut));
        localizedOut.write('A');
        System.out.println("写入后原缓冲区内容 -> " + originalOut.toString());
    }
}
