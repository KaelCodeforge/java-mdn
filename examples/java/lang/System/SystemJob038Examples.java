import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.channels.Channel;
import java.security.Permission;
import java.util.Arrays;
import java.util.Map;
import java.util.Properties;

public class SystemJob038Examples {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class RecordingSecurityManager extends SecurityManager {
        int exitStatus = Integer.MIN_VALUE;

        @Override
        public void checkPermission(Permission permission) {
        }

        @Override
        public void checkExit(int status) {
            exitStatus = status;
            throw new SecurityException("退出被示例安全管理器拦截: " + status);
        }
    }

    static class FixedHashCodeKey {
        @Override
        public int hashCode() {
            return 7;
        }
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        System.setProperty("java-mdn.job038.overview", "ok");
        System.out.println("读取自定义系统属性 -> " + System.getProperty("java-mdn.job038.overview"));
        System.clearProperty("java-mdn.job038.overview");
        System.out.println("清理后再次读取 -> " + System.getProperty("java-mdn.job038.overview"));
        int[] source = {1, 2, 3};
        int[] destination = new int[3];
        System.arraycopy(source, 0, destination, 0, source.length);
        System.out.println("arraycopy 复制结果 -> " + Arrays.toString(destination));
        System.out.println("行分隔符长度大于 0 -> " + (System.lineSeparator().length() > 0));

        section("arraycopy-basic");
        int[] ints = {10, 20, 30, 40, 50};
        int[] target = new int[5];
        System.arraycopy(ints, 1, target, 2, 3);
        System.out.println("复制 3 个元素后的目标数组 -> " + Arrays.toString(target));
        String[] names = {"a", "b"};
        String[] copied = new String[4];
        System.arraycopy(names, 0, copied, 1, 2);
        System.out.println("对象数组复制结果 -> " + Arrays.toString(copied));

        section("arraycopy-overlap");
        int[] data = {1, 2, 3, 4, 5};
        System.arraycopy(data, 0, data, 1, 4);
        System.out.println("向后重叠复制 -> " + Arrays.toString(data));
        int[] data2 = {1, 2, 3, 4, 5};
        System.arraycopy(data2, 1, data2, 0, 4);
        System.out.println("向前重叠复制 -> " + Arrays.toString(data2));

        section("arraycopy-errors");
        try {
            System.arraycopy(null, 0, new int[2], 0, 1);
        } catch (NullPointerException e) {
            System.out.println("源数组为 null -> " + e.getClass().getSimpleName());
        }
        try {
            System.arraycopy(new int[2], 0, null, 0, 1);
        } catch (NullPointerException e) {
            System.out.println("目标数组为 null -> " + e.getClass().getSimpleName());
        }
        try {
            System.arraycopy(new int[2], 0, new long[2], 0, 1);
        } catch (ArrayStoreException e) {
            System.out.println("基本类型不同 -> " + e.getClass().getSimpleName());
        }
        try {
            System.arraycopy(new int[2], 0, new String[2], 0, 1);
        } catch (ArrayStoreException e) {
            System.out.println("基本类型复制到引用数组 -> " + e.getClass().getSimpleName());
        }
        try {
            System.arraycopy(new int[2], 1, new int[2], 0, 5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("复制范围越界 -> " + (e instanceof IndexOutOfBoundsException));
        }
        Object[] objects = {"a", "b", Integer.valueOf(42), "d"};
        String[] strings = new String[4];
        try {
            System.arraycopy(objects, 0, strings, 0, 4);
        } catch (ArrayStoreException e) {
            System.out.println("元素类型不兼容 -> " + e.getClass().getSimpleName()
                    + "，部分复制结果 " + Arrays.toString(strings));
        }

        section("clearProperty-basic");
        System.setProperty("java-mdn.job038.clear", "old-value");
        System.out.println("clearProperty 返回旧值 -> " + System.clearProperty("java-mdn.job038.clear"));
        System.out.println("属性已不存在 -> " + (System.getProperty("java-mdn.job038.clear") == null));
        System.out.println("再次清除不存在的属性 -> " + System.clearProperty("java-mdn.job038.clear"));

        section("clearProperty-errors");
        try {
            System.clearProperty(null);
        } catch (NullPointerException e) {
            System.out.println("key 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            System.clearProperty("");
        } catch (IllegalArgumentException e) {
            System.out.println("key 为空字符串 -> " + e.getClass().getSimpleName());
        }

        section("console-basic");
        java.io.Console console = System.console();
        System.out.println("当前运行环境是否连接控制台 -> " + (console != null));
        System.out.println("多次调用返回同一结果 -> " + (System.console() == System.console()));

        section("currentTimeMillis-basic");
        long before = System.currentTimeMillis();
        long sum = 0;
        for (int i = 0; i < 100000; i++) {
            sum += i;
        }
        long after = System.currentTimeMillis();
        System.out.println("时间戳为正数 -> " + (before > 0));
        System.out.println("后一次调用不早于前一次 -> " + (after >= before));
        System.out.println("计算校验 -> " + (sum == 4999950000L));

        section("err-basic");
        ByteArrayOutputStream errBuffer = new ByteArrayOutputStream();
        PrintStream savedErr = System.err;
        try {
            System.setErr(new PrintStream(errBuffer, true));
            System.err.println("job038-error-line");
        } finally {
            System.setErr(savedErr);
        }
        System.out.println("重定向期间捕获到的 err 内容 -> " + errBuffer.toString().trim());
        System.out.println("err 是 PrintStream -> " + (System.err instanceof PrintStream));
        System.out.println("err 与 out 是两个不同的流 -> " + (System.err != System.out));

        section("exit-intercepted");
        RecordingSecurityManager exitManager = new RecordingSecurityManager();
        SecurityManager savedForExit = System.getSecurityManager();
        try {
            System.setSecurityManager(exitManager);
            System.exit(7);
        } catch (SecurityException e) {
            System.out.println("System.exit(7) 被安全管理器拦截 -> " + e.getClass().getSimpleName());
        } finally {
            System.setSecurityManager(savedForExit);
        }
        System.out.println("checkExit 收到的状态码 -> " + exitManager.exitStatus);
        System.out.println("安全管理器已恢复 -> " + (System.getSecurityManager() == savedForExit));

        section("gc-basic");
        byte[] garbage = new byte[64 * 1024];
        garbage = null;
        System.gc();
        System.out.println("System.gc() 正常返回 -> true");
        System.out.println("调用后仍可分配新对象 -> " + (new byte[16] != null));

        section("getProperties-basic");
        Properties first = System.getProperties();
        Properties second = System.getProperties();
        System.out.println("两次调用返回同一个 Properties 对象 -> " + (first == second));
        System.out.println("包含 java.version 属性 -> " + first.containsKey("java.version"));
        System.out.println("包含 os.name 属性 -> " + first.containsKey("os.name"));
        first.setProperty("java-mdn.job038.props", "via-getProperties");
        System.out.println("修改返回的 Properties 立即生效 -> " + System.getProperty("java-mdn.job038.props"));
        System.clearProperty("java-mdn.job038.props");
        System.out.println("清理后读取 -> " + first.getProperty("java-mdn.job038.props"));

        section("getProperty-basic");
        System.setProperty("java-mdn.job038.greet", "hello");
        System.out.println("读取已有属性 -> " + System.getProperty("java-mdn.job038.greet"));
        System.out.println("读取不存在的属性（无默认值）-> " + System.getProperty("java-mdn.job038.missing"));
        System.out.println("读取不存在的属性（带默认值）-> " + System.getProperty("java-mdn.job038.missing", "fallback"));
        System.out.println("读取已有属性时不使用默认值 -> " + System.getProperty("java-mdn.job038.greet", "fallback"));
        System.clearProperty("java-mdn.job038.greet");

        section("getProperty-errors");
        try {
            System.getProperty(null);
        } catch (NullPointerException e) {
            System.out.println("key 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            System.getProperty("");
        } catch (IllegalArgumentException e) {
            System.out.println("key 为空字符串 -> " + e.getClass().getSimpleName());
        }
        try {
            System.getProperty(null, "fallback");
        } catch (NullPointerException e) {
            System.out.println("带默认值的重载 key 为 null -> " + e.getClass().getSimpleName());
        }

        section("getSecurityManager-basic");
        System.out.println("默认情况下没有安全管理器 -> " + (System.getSecurityManager() == null));
        SecurityManager installed = new RecordingSecurityManager();
        try {
            System.setSecurityManager(installed);
            System.out.println("安装后 getSecurityManager 返回同一个对象 -> " + (System.getSecurityManager() == installed));
        } finally {
            System.setSecurityManager(null);
        }
        System.out.println("移除后再次返回 null -> " + (System.getSecurityManager() == null));

        section("getenv-basic");
        Map<String, String> environment = System.getenv();
        System.out.println("环境变量表非空 -> " + (!environment.isEmpty()));
        String anyName = environment.keySet().iterator().next();
        System.out.println("getenv(name) 与映射中的值一致 -> "
                + System.getenv(anyName).equals(environment.get(anyName)));
        System.out.println("查询未定义的变量 -> " + System.getenv("JAVA_MDN_JOB038_NOT_DEFINED"));
        try {
            environment.put("JAVA_MDN_JOB038", "x");
        } catch (UnsupportedOperationException e) {
            System.out.println("返回的映射不可修改 -> " + e.getClass().getSimpleName());
        }

        section("getenv-errors");
        try {
            System.getenv(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            System.getenv().get(null);
        } catch (NullPointerException e) {
            System.out.println("映射查询 null 键 -> " + e.getClass().getSimpleName());
        }
        System.out.println("查询一个肯定未设置的变量 -> " + System.getenv("JAVA_MDN_JOB038_UNSET_VARIABLE"));

        section("identityHashCode-basic");
        System.out.println("null 的身份哈希码 -> " + System.identityHashCode(null));
        FixedHashCodeKey key = new FixedHashCodeKey();
        System.out.println("对象自己重写的 hashCode -> " + key.hashCode());
        System.out.println("身份哈希码对同一对象保持不变 -> "
                + (System.identityHashCode(key) == System.identityHashCode(key)));
        Object another = new Object();
        System.out.println("普通对象的身份哈希码对同一对象也保持稳定 -> "
                + (System.identityHashCode(another) == System.identityHashCode(another)));

        section("in-basic");
        System.out.println("System.in 非 null -> " + (System.in != null));
        System.out.println("System.in 是 InputStream -> " + (System.in instanceof InputStream));
        InputStream savedIn = System.in;
        int firstByte;
        try {
            System.setIn(new ByteArrayInputStream(new byte[] {'h', 'i'}));
            firstByte = System.in.read();
        } finally {
            System.setIn(savedIn);
        }
        System.out.println("重定向后读取第一个字节 -> " + firstByte);
        System.out.println("标准输入流已恢复 -> " + (System.in == savedIn));

        section("inheritedChannel-basic");
        Channel channel = System.inheritedChannel();
        System.out.println("inheritedChannel() 返回 -> " + channel);
        System.out.println("没有继承通道时结果为 null -> " + (channel == null));

        section("lineSeparator-basic");
        String separator = System.lineSeparator();
        System.out.println("与初始 line.separator 属性相同 -> "
                + separator.equals(System.getProperty("line.separator")));
        System.out.println("是 \\n 或 \\r\\n 之一 -> " + (separator.equals("\n") || separator.equals("\r\n")));
        String savedSeparator = System.getProperty("line.separator");
        try {
            System.setProperty("line.separator", "X");
            System.out.println("修改属性后 lineSeparator 仍返回初始值 -> "
                    + System.lineSeparator().equals(separator));
        } finally {
            System.setProperty("line.separator", savedSeparator);
        }

        section("load-errors");
        try {
            System.load("/no/such/directory/libjob038.dylib");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("不存在的绝对路径 -> UnsatisfiedLinkError");
        }
        try {
            System.load("relative/libjob038.dylib");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("相对路径 -> UnsatisfiedLinkError");
        }
        try {
            System.load(null);
        } catch (NullPointerException e) {
            System.out.println("filename 为 null -> NullPointerException");
        }

        section("loadLibrary-errors");
        try {
            System.loadLibrary("job038_definitely_missing_lib");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("不存在的库名 -> UnsatisfiedLinkError");
        }
        try {
            System.loadLibrary("sub/dir");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("库名包含路径分隔符 -> UnsatisfiedLinkError");
        }
        try {
            System.loadLibrary(null);
        } catch (NullPointerException e) {
            System.out.println("libraryName 为 null -> NullPointerException");
        }

        section("mapLibraryName-basic");
        String mapped = System.mapLibraryName("demo");
        System.out.println("映射结果包含库名 -> " + mapped.contains("demo"));
        System.out.println("映射结果不等于原始库名 -> " + !mapped.equals("demo"));
        System.out.println("相同库名每次映射结果一致 -> " + mapped.equals(System.mapLibraryName("demo")));
        try {
            System.mapLibraryName(null);
        } catch (NullPointerException e) {
            System.out.println("libraryName 为 null -> NullPointerException");
        }

        section("nanoTime-basic");
        long start = System.nanoTime();
        long sumValue = 0;
        for (int i = 0; i < 100000; i++) {
            sumValue += i;
        }
        long elapsed = System.nanoTime() - start;
        System.out.println("计算校验 -> " + (sumValue == 4999950000L));
        System.out.println("测量到的耗时非负 -> " + (elapsed >= 0));
        long t0 = System.nanoTime();
        long t1 = System.nanoTime();
        System.out.println("后一次减前一次非负 -> " + (t1 - t0 >= 0));

        section("out-basic");
        System.out.println("通过 System.out 输出这一行");
        System.out.println("out 是非 null 的 PrintStream -> "
                + (System.out != null && System.out instanceof PrintStream));
        System.out.println("out 与 err 不是同一个流 -> " + (System.out != System.err));

        section("runFinalization-basic");
        System.runFinalization();
        System.out.println("System.runFinalization() 正常返回 -> true");
        System.out.println("调用后虚拟机仍可继续运行 -> " + (Runtime.getRuntime().totalMemory() > 0));

        section("runFinalizersOnExit-basic");
        System.runFinalizersOnExit(false);
        System.out.println("禁用退出时终结正常返回 -> true");
        RecordingSecurityManager finalizerManager = new RecordingSecurityManager();
        SecurityManager savedForFinalizer = System.getSecurityManager();
        try {
            System.setSecurityManager(finalizerManager);
            System.runFinalizersOnExit(true);
        } catch (SecurityException e) {
            System.out.println("启用时被安全管理器拦截 -> " + e.getClass().getSimpleName());
        } finally {
            System.setSecurityManager(savedForFinalizer);
        }
        System.out.println("checkExit 收到的状态码 -> " + finalizerManager.exitStatus);
        System.out.println("安全管理器已恢复 -> " + (System.getSecurityManager() == savedForFinalizer));
    }
}
