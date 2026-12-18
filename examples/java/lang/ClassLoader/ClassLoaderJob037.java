import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/** ClassLoader 的加载、定义、资源与包相关方法演示 */
public class ClassLoaderJob037 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class DemoLoader extends ClassLoader {
        DemoLoader() {
            super();
        }

        DemoLoader(ClassLoader parent) {
            super(parent);
        }

        Class<?> loadWithResolve(String name, boolean resolve) throws ClassNotFoundException {
            return loadClass(name, resolve);
        }

        Class<?> findClassPublic(String name) throws ClassNotFoundException {
            return findClass(name);
        }

        Class<?> defineClassPublic(String name, byte[] array, int off, int length) {
            return defineClass(name, array, off, length);
        }

        Class<?> defineClassPublic(String name, byte[] array, int off, int length, ProtectionDomain protectionDomain) {
            return defineClass(name, array, off, length, protectionDomain);
        }

        Class<?> defineClassBytesPublic(byte[] array, int off, int length) {
            return defineClass(array, off, length);
        }

        Class<?> defineClassBufferPublic(String name, ByteBuffer buffer, ProtectionDomain protectionDomain) {
            return defineClass(name, buffer, protectionDomain);
        }

        Package definePackagePublic(String name, String specTitle, String specVersion, String specVendor,
                                    String implTitle, String implVersion, String implVendor, URL sealBase) {
            return definePackage(name, specTitle, specVersion, specVendor, implTitle, implVersion, implVendor, sealBase);
        }

        Package getPackagePublic(String name) {
            return getPackage(name);
        }

        Package[] getPackagesPublic() {
            return getPackages();
        }

        Class<?> findLoadedClassPublic(String name) {
            return findLoadedClass(name);
        }

        Class<?> findSystemClassPublic(String name) throws ClassNotFoundException {
            return findSystemClass(name);
        }

        String findLibraryPublic(String name) {
            return findLibrary(name);
        }

        URL findResourcePublic(String name) {
            return findResource(name);
        }

        Enumeration<URL> findResourcesPublic(String name) throws IOException {
            return findResources(name);
        }

        Object getClassLoadingLockPublic(String className) {
            return getClassLoadingLock(className);
        }
    }

    static class ParallelLoader extends ClassLoader {
        static {
            registerAsParallelCapable();
        }

        Object lockOf(String name) {
            return getClassLoadingLock(name);
        }
    }

    static class BytesLoader extends DemoLoader {
        private final String target;
        private final byte[] bytes;

        BytesLoader(String target, byte[] bytes) {
            super(null);
            this.target = target;
            this.bytes = bytes;
        }

        @Override
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            if (target.equals(name)) {
                return defineClassPublic(name, bytes, 0, bytes.length);
            }
            throw new ClassNotFoundException(name);
        }
    }

    static class ResourceLoader extends DemoLoader {
        private final URL url;

        ResourceLoader(URL url) {
            super(null);
            this.url = url;
        }

        @Override
        protected URL findResource(String name) {
            return "demo.txt".equals(name) ? url : null;
        }

        @Override
        protected Enumeration<URL> findResources(String name) {
            if ("demo.txt".equals(name)) {
                return Collections.enumeration(Collections.singletonList(url));
            }
            return Collections.emptyEnumeration();
        }
    }

    static class LibraryLoader extends DemoLoader {
        @Override
        protected String findLibrary(String libraryName) {
            return "native".equals(libraryName) ? "/demo/libnative.so" : null;
        }
    }

    static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        in.close();
        return out.toByteArray();
    }

    public static void main(String[] args) throws Exception {
        byte[] classBytes = readAll(ClassLoaderJob037.class.getResourceAsStream("ClassLoaderJob037.class"));

        section("constructors-basic");
        DemoLoader withDefaultParent = new DemoLoader();
        System.out.println("无参构造器的父加载器是系统加载器："
                + (withDefaultParent.getParent() == ClassLoader.getSystemClassLoader()));
        DemoLoader withNullParent = new DemoLoader(null);
        System.out.println("指定 parent 为 null 时 getParent：" + withNullParent.getParent());
        DemoLoader withSystemParent = new DemoLoader(ClassLoader.getSystemClassLoader());
        System.out.println("指定系统加载器为 parent：" + (withSystemParent.getParent() == ClassLoader.getSystemClassLoader()));

        section("clearAssertionStatus-basic");
        DemoLoader assertions = new DemoLoader(null);
        assertions.setDefaultAssertionStatus(true);
        assertions.setClassAssertionStatus("ClassLoaderJob037", true);
        Class<?> asserted = assertions.defineClassPublic("ClassLoaderJob037", classBytes, 0, classBytes.length);
        System.out.println("清除前断言状态：" + asserted.desiredAssertionStatus());
        assertions.clearAssertionStatus();
        System.out.println("清除后断言状态：" + asserted.desiredAssertionStatus());

        section("defineClass-bytes");
        DemoLoader loader1 = new DemoLoader(null);
        Class<?> defined1 = loader1.defineClassPublic("ClassLoaderJob037", classBytes, 0, classBytes.length);
        System.out.println("defineClass(String, byte[], int, int) 得到：" + defined1.getName()
                + "，定义加载器就是它：" + (defined1.getClassLoader() == loader1));

        section("defineClass-offset");
        byte[] padded = new byte[classBytes.length + 3];
        System.arraycopy(classBytes, 0, padded, 3, classBytes.length);
        DemoLoader loader2 = new DemoLoader(null);
        Class<?> defined2 = loader2.defineClassPublic("ClassLoaderJob037", padded, 3, classBytes.length);
        System.out.println("带偏移定义成功：" + defined2.getName());

        section("defineClass-protection-domain");
        DemoLoader loader3 = new DemoLoader(null);
        Class<?> defined3 = loader3.defineClassPublic("ClassLoaderJob037", classBytes, 0, classBytes.length, null);
        System.out.println("domain 为 null 时用默认域：" + (defined3.getProtectionDomain() != null));

        section("defineClass-byte-buffer");
        DemoLoader loader4 = new DemoLoader(null);
        Class<?> defined4 = loader4.defineClassBufferPublic("ClassLoaderJob037", ByteBuffer.wrap(classBytes), null);
        System.out.println("ByteBuffer 重载得到：" + defined4.getName());

        section("defineClass-unnamed");
        DemoLoader loader5 = new DemoLoader(null);
        Class<?> defined5 = loader5.defineClassBytesPublic(classBytes, 0, classBytes.length);
        System.out.println("不传 name 的旧重载得到：" + defined5.getName());

        section("defineClass-errors");
        DemoLoader errorLoader = new DemoLoader(null);
        try {
            errorLoader.defineClassPublic("Broken", new byte[]{1, 2, 3}, 0, 3);
        } catch (ClassFormatError e) {
            System.out.println("非法字节码抛：" + e.getClass().getSimpleName());
        }
        try {
            new DemoLoader(null).defineClassPublic("WrongName", classBytes, 0, classBytes.length);
        } catch (NoClassDefFoundError e) {
            System.out.println("name 与字节码不符抛：" + e.getClass().getSimpleName());
        }
        try {
            new DemoLoader(null).defineClassPublic("java.lang.Fake", classBytes, 0, classBytes.length);
        } catch (SecurityException e) {
            System.out.println("java. 开头包名抛：" + e.getClass().getSimpleName());
        }
        try {
            new DemoLoader(null).defineClassPublic("ClassLoaderJob037", classBytes, -1, classBytes.length);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("偏移越界属于 IndexOutOfBoundsException：" + (e instanceof IndexOutOfBoundsException));
        }

        section("definePackage-basic");
        DemoLoader pkgLoader = new DemoLoader(null);
        Package pkg = pkgLoader.definePackagePublic("demo.pkg", "SpecTitle", "1.0", "SpecVendor",
                "ImplTitle", "1.0", "ImplVendor", null);
        System.out.println("包名：" + pkg.getName() + "，spec：" + pkg.getSpecificationTitle()
                + " " + pkg.getSpecificationVersion() + "，实现者：" + pkg.getImplementationVendor()
                + "，密封：" + pkg.isSealed());
        try {
            pkgLoader.definePackagePublic("demo.pkg", null, null, null, null, null, null, null);
        } catch (IllegalArgumentException e) {
            System.out.println("重复定义抛：" + e.getClass().getSimpleName());
        }

        section("findClass-basic");
        DemoLoader findBase = new DemoLoader(null);
        try {
            findBase.findClassPublic("demo.Missing");
        } catch (ClassNotFoundException e) {
            System.out.println("默认实现抛：" + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
        }
        BytesLoader findOverride = new BytesLoader("ClassLoaderJob037", classBytes);
        System.out.println("重写 findClass 找到：" + findOverride.findClassPublic("ClassLoaderJob037").getName());

        section("findLibrary-basic");
        DemoLoader libBase = new DemoLoader(null);
        System.out.println("默认实现返回：" + libBase.findLibraryPublic("native"));
        LibraryLoader libOverride = new LibraryLoader();
        System.out.println("重写返回路径：" + libOverride.findLibraryPublic("native")
                + "，其他名字：" + libOverride.findLibraryPublic("other"));

        section("findLoadedClass-basic");
        BytesLoader loaded = new BytesLoader("ClassLoaderJob037", classBytes);
        System.out.println("加载前：" + loaded.findLoadedClassPublic("ClassLoaderJob037"));
        loaded.loadClass("ClassLoaderJob037");
        System.out.println("加载后：" + loaded.findLoadedClassPublic("ClassLoaderJob037").getName());

        section("findResource-basic");
        DemoLoader resBase = new DemoLoader(null);
        System.out.println("默认 findResource 返回：" + resBase.findResourcePublic("demo.txt"));
        ResourceLoader resOverride = new ResourceLoader(new URL("file:/demo/res.txt"));
        System.out.println("重写 findResource 返回：" + resOverride.findResourcePublic("demo.txt").getPath());
        System.out.println("未命中返回：" + resOverride.findResourcePublic("other.txt"));

        section("findResources-basic");
        DemoLoader findResBase = new DemoLoader(null);
        System.out.println("默认 findResources 没有元素：" + !findResBase.findResourcesPublic("demo.txt").hasMoreElements());
        ResourceLoader findResOverride = new ResourceLoader(new URL("file:/demo/res.txt"));
        System.out.println("重写返回第一个：" + findResOverride.findResourcesPublic("demo.txt").nextElement().getPath());
        System.out.println("未命中为空：" + !findResOverride.findResourcesPublic("other.txt").hasMoreElements());

        section("findSystemClass-basic");
        DemoLoader sysFinder = new DemoLoader(null);
        Class<?> viaSystem = sysFinder.findSystemClassPublic("java.lang.String");
        System.out.println("通过系统加载器找到：" + viaSystem.getName() + "，就是 String.class：" + (viaSystem == String.class));
        try {
            sysFinder.findSystemClassPublic("demo.NoSuchClass");
        } catch (ClassNotFoundException e) {
            System.out.println("找不到抛：" + e.getClass().getSimpleName());
        }

        section("getClassLoadingLock-basic");
        DemoLoader plain = new DemoLoader(null);
        Object plainLock = plain.getClassLoadingLockPublic("demo.Foo");
        System.out.println("未注册并行能力时锁就是加载器本身：" + (plainLock == plain));
        ParallelLoader parallel = new ParallelLoader();
        Object lockA1 = parallel.lockOf("demo.Foo");
        Object lockA2 = parallel.lockOf("demo.Foo");
        Object lockB = parallel.lockOf("demo.Bar");
        System.out.println("并行加载器按类名分配锁：同类名相同 " + (lockA1 == lockA2)
                + "，不同类名不同 " + (lockA1 != lockB) + "，不是加载器本身 " + (lockA1 != parallel));
        try {
            parallel.lockOf(null);
        } catch (NullPointerException e) {
            System.out.println("并行加载器传 null 抛：" + e.getClass().getSimpleName());
        }

        section("getPackage-basic");
        DemoLoader getPkgLoader = new DemoLoader(null);
        getPkgLoader.definePackagePublic("demo.pkg", "SpecTitle", "1.0", "SpecVendor",
                "ImplTitle", "1.0", "ImplVendor", null);
        System.out.println("已定义的包：" + getPkgLoader.getPackagePublic("demo.pkg").getName());
        System.out.println("未定义的包：" + getPkgLoader.getPackagePublic("demo.none"));

        section("getPackages-basic");
        DemoLoader allPkgs = new DemoLoader(null);
        allPkgs.definePackagePublic("demo.one", null, null, null, null, null, null, null);
        allPkgs.definePackagePublic("demo.two", null, null, null, null, null, null, null);
        Package[] packages = allPkgs.getPackagesPublic();
        List<String> names = new ArrayList<>();
        for (Package p : packages) {
            names.add(p.getName());
        }
        System.out.println("包含 demo.one：" + names.contains("demo.one") + "，包含 demo.two：" + names.contains("demo.two"));

        section("getParent-basic");
        ClassLoader system = ClassLoader.getSystemClassLoader();
        System.out.println("系统加载器非 null：" + (system != null));
        System.out.println("无参构造的父加载器就是系统加载器：" + (new DemoLoader().getParent() == system));
        System.out.println("parent 传 null 时返回：" + new DemoLoader(null).getParent());

        section("getResource-basic");
        URL own = system.getResource("ClassLoaderJob037.class");
        System.out.println("系统加载器找到自身 class 资源：" + (own != null)
                + "，文件名：" + new File(own.getFile()).getName());
        System.out.println("找不到的资源返回：" + system.getResource("no/such/resource.txt"));
        ResourceLoader resourceLoader = new ResourceLoader(new URL("file:/demo/res.txt"));
        System.out.println("找不到时回退到 findResource：" + resourceLoader.getResource("demo.txt").getPath());

        section("getResourceAsStream-basic");
        InputStream stream = system.getResourceAsStream("ClassLoaderJob037.class");
        byte[] fromStream = readAll(stream);
        System.out.println("读到的流非空：" + (fromStream.length == classBytes.length) + "，与原始字节一致：" + Arrays.equals(fromStream, classBytes));
        System.out.println("不存在的资源返回：" + system.getResourceAsStream("no/such/resource.txt"));

        section("getResources-basic");
        Enumeration<URL> resources = system.getResources("ClassLoaderJob037.class");
        List<String> files = new ArrayList<>();
        while (resources.hasMoreElements()) {
            files.add(new File(resources.nextElement().getFile()).getName());
        }
        System.out.println("找到的资源个数：" + files.size() + "，第一个：" + files.get(0));
        System.out.println("不存在的资源枚举为空：" + !system.getResources("no/such/resource.txt").hasMoreElements());

        section("getSystemClassLoader-basic");
        ClassLoader first = ClassLoader.getSystemClassLoader();
        ClassLoader second = ClassLoader.getSystemClassLoader();
        System.out.println("系统加载器非 null：" + (first != null) + "，两次调用是同一个实例：" + (first == second));
        System.out.println("它就是默认 Thread 的上下文类加载器："
                + (Thread.currentThread().getContextClassLoader() == first));

        section("getSystemResource-basic");
        URL sysUrl = ClassLoader.getSystemResource("ClassLoaderJob037.class");
        System.out.println("系统资源非 null：" + (sysUrl != null)
                + "，文件名：" + new File(sysUrl.getFile()).getName());
        System.out.println("不存在的系统资源返回：" + ClassLoader.getSystemResource("no/such/resource.txt"));

        section("getSystemResourceAsStream-basic");
        InputStream sysStream = ClassLoader.getSystemResourceAsStream("ClassLoaderJob037.class");
        byte[] sysBytes = readAll(sysStream);
        System.out.println("系统资源流字节数一致：" + (sysBytes.length == classBytes.length));
        System.out.println("不存在的系统资源流返回：" + ClassLoader.getSystemResourceAsStream("no/such/resource.txt"));

        section("getSystemResources-basic");
        Enumeration<URL> sysResources = ClassLoader.getSystemResources("ClassLoaderJob037.class");
        int sysCount = 0;
        while (sysResources.hasMoreElements()) {
            sysResources.nextElement();
            sysCount++;
        }
        System.out.println("系统资源枚举个数：" + sysCount);
        System.out.println("不存在的系统资源枚举为空："
                + !ClassLoader.getSystemResources("no/such/resource.txt").hasMoreElements());

        section("loadClass-basic");
        DemoLoader plainLoader = new DemoLoader();
        Class<?> stringClass = plainLoader.loadClass("java.lang.String");
        System.out.println("委派给父加载器加载：" + stringClass.getName() + "，就是 String.class：" + (stringClass == String.class));
        try {
            plainLoader.loadClass("demo.NoSuchClass");
        } catch (ClassNotFoundException e) {
            System.out.println("找不到抛：" + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
        }

        section("loadClass-resolve");
        BytesLoader bytesLoader = new BytesLoader("ClassLoaderJob037", classBytes);
        Class<?> resolved = bytesLoader.loadWithResolve("ClassLoaderJob037", true);
        System.out.println("resolve 为 true 时返回：" + resolved.getName()
                + "，由自定义加载器定义：" + (resolved.getClassLoader() == bytesLoader));
        Class<?> unresolved = new BytesLoader("ClassLoaderJob037", classBytes).loadWithResolve("ClassLoaderJob037", false);
        System.out.println("resolve 为 false 时同样返回：" + unresolved.getName());

        section("loadClass-delegation");
        ResourceLoader resLoader = new ResourceLoader(new URL("file:/demo/res.txt"));
        Class<?> delegated = resLoader.loadClass("java.util.ArrayList");
        System.out.println("自定义加载器先委派父加载器：" + (delegated == ArrayList.class));
        BytesLoader ownLoader = new BytesLoader("ClassLoaderJob037", classBytes);
        Class<?> ownClass = ownLoader.loadClass("ClassLoaderJob037");
        System.out.println("父加载器找不到时由本加载器的 findClass 定义：" + (ownClass.getClassLoader() == ownLoader)
                + "，findLoadedClass 已记录：" + (ownLoader.findLoadedClassPublic("ClassLoaderJob037") != null));
    }
}
