import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Arrays;

public class ClassLoaderJob038Examples {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class ParallelLoaderJob038 extends ClassLoader {
        static final boolean REGISTERED;
        static {
            REGISTERED = registerAsParallelCapable();
        }

        static boolean registerAgain() {
            return registerAsParallelCapable();
        }
    }

    static class PlainLoaderJob038 extends ClassLoader {
    }

    static class ChildLoaderJob038 extends PlainLoaderJob038 {
        static final boolean REGISTERED;
        static {
            REGISTERED = registerAsParallelCapable();
        }
    }

    static class TargetJob038 {
    }

    static class IsolatedJob038 extends ClassLoader {
        IsolatedJob038() {
            super(null);
        }

        @Override
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            try {
                InputStream in = ClassLoaderJob038Examples.class
                        .getResourceAsStream("ClassLoaderJob038Examples$TargetJob038.class");
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] buffer = new byte[4096];
                int n;
                while ((n = in.read(buffer)) > 0) {
                    out.write(buffer, 0, n);
                }
                in.close();
                byte[] bytes = out.toByteArray();
                return defineClass(name, bytes, 0, bytes.length);
            } catch (Exception e) {
                throw new ClassNotFoundException(name, e);
            }
        }

        void resolve(Class<?> type) {
            resolveClass(type);
        }

        void assignSigners(Class<?> type, Object[] signers) {
            setSigners(type, signers);
        }
    }

    public static void main(String[] args) throws Exception {
        final String targetName = "ClassLoaderJob038Examples$TargetJob038";

        section("registerAsParallelCapable-basic");
        System.out.println("直接子类在静态初始化中注册 -> " + ParallelLoaderJob038.REGISTERED);
        System.out.println("已注册的加载器再次调用 -> " + ParallelLoaderJob038.registerAgain());
        System.out.println("父类未注册的子类尝试注册 -> " + ChildLoaderJob038.REGISTERED);
        System.out.println("示例加载器都是 ClassLoader 的子类 -> "
                + (ClassLoader.class.isAssignableFrom(ParallelLoaderJob038.class)
                && ClassLoader.class.isAssignableFrom(ChildLoaderJob038.class)));

        section("resolveClass-basic");
        IsolatedJob038 resolveLoader = new IsolatedJob038();
        Class<?> resolvedClass = resolveLoader.loadClass(targetName);
        resolveLoader.resolve(resolvedClass);
        System.out.println("resolveClass 对已链接的类调用后正常返回 -> true");
        try {
            resolveLoader.resolve(null);
        } catch (NullPointerException e) {
            System.out.println("resolveClass(null) -> " + e.getClass().getSimpleName());
        }

        section("setClassAssertionStatus-basic");
        IsolatedJob038 classLoader = new IsolatedJob038();
        classLoader.setDefaultAssertionStatus(false);
        classLoader.setClassAssertionStatus(targetName, true);
        Class<?> classEnabled = classLoader.loadClass(targetName);
        System.out.println("单独为类开启断言后的 desiredAssertionStatus -> " + classEnabled.desiredAssertionStatus());
        classLoader.setClassAssertionStatus(targetName, false);
        System.out.println("再为同一个类关闭断言后的 desiredAssertionStatus -> " + classEnabled.desiredAssertionStatus());

        section("setDefaultAssertionStatus-basic");
        IsolatedJob038 defaultOnLoader = new IsolatedJob038();
        defaultOnLoader.setDefaultAssertionStatus(true);
        Class<?> defaultOnClass = defaultOnLoader.loadClass(targetName);
        System.out.println("默认开启断言 -> " + defaultOnClass.desiredAssertionStatus());
        IsolatedJob038 defaultOffLoader = new IsolatedJob038();
        defaultOffLoader.setDefaultAssertionStatus(false);
        Class<?> defaultOffClass = defaultOffLoader.loadClass(targetName);
        System.out.println("默认关闭断言 -> " + defaultOffClass.desiredAssertionStatus());

        section("setPackageAssertionStatus-basic");
        IsolatedJob038 packageOnLoader = new IsolatedJob038();
        packageOnLoader.setDefaultAssertionStatus(false);
        packageOnLoader.setPackageAssertionStatus(null, true);
        Class<?> packageOnClass = packageOnLoader.loadClass(targetName);
        System.out.println("未命名包默认开启断言 -> " + packageOnClass.desiredAssertionStatus());
        IsolatedJob038 packageOffLoader = new IsolatedJob038();
        packageOffLoader.setDefaultAssertionStatus(true);
        packageOffLoader.setPackageAssertionStatus(null, false);
        Class<?> packageOffClass = packageOffLoader.loadClass(targetName);
        System.out.println("未命名包默认关闭（覆盖加载器默认开启）-> " + packageOffClass.desiredAssertionStatus());

        section("setSigners-basic");
        IsolatedJob038 signersLoader = new IsolatedJob038();
        Class<?> signersClass = signersLoader.loadClass(targetName);
        signersLoader.assignSigners(signersClass, new Object[] {"signer-A", "signer-B"});
        System.out.println("设置后的 signers -> " + Arrays.toString(signersClass.getSigners()));
        signersLoader.assignSigners(signersClass, null);
        System.out.println("清空后的 signers -> " + signersClass.getSigners());
        System.out.println("通过自定义 ClassLoader 子类调用 setSigners -> "
                + ClassLoader.class.isAssignableFrom(IsolatedJob038.class));
    }
}
