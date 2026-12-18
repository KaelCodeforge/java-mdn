import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/** ServiceLoader 的成员示例：服务声明文件、懒加载、缓存、reload 与 toString */
public class ServiceLoaderBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 服务类型 */
    public interface Greeter {
        String greet();
    }

    /** 提供者一：必须有无参构造器 */
    public static class EnglishGreeter implements Greeter {
        public EnglishGreeter() {
        }

        public String greet() {
            return "hello";
        }
    }

    /** 提供者二 */
    public static class FrenchGreeter implements Greeter {
        public FrenchGreeter() {
        }

        public String greet() {
            return "bonjour";
        }
    }

    /** 在临时目录里放一份 META-INF/services 声明文件，并用 URLClassLoader 指向它 */
    static ClassLoader providerLoader() throws IOException {
        File dir = Files.createTempDirectory("serviceloader-demo").toFile();
        dir.deleteOnExit();
        File meta = new File(dir, "META-INF" + File.separator + "services");
        if (!meta.mkdirs() && !meta.isDirectory()) {
            throw new IOException("无法创建目录：" + meta);
        }
        meta.deleteOnExit();
        File config = new File(meta, Greeter.class.getName());
        config.deleteOnExit();
        Files.write(config.toPath(), Arrays.asList(
                "# 每行一个提供者类名，井号之后是注释",
                "ServiceLoaderBasics$EnglishGreeter",
                "  ServiceLoaderBasics$FrenchGreeter   # 行首尾空白会被忽略"), StandardCharsets.UTF_8);
        return new URLClassLoader(new URL[] {dir.toURI().toURL()},
                ServiceLoaderBasics.class.getClassLoader());
    }

    static List<String> greetings(ServiceLoader<Greeter> loader) {
        List<String> out = new ArrayList<String>();
        for (Greeter g : loader) {
            out.add(g.greet());
        }
        return out;
    }

    public static void main(String[] args) throws Exception {
        section("class-demo");
        ServiceLoader<Greeter> demo = ServiceLoader.load(Greeter.class, providerLoader());
        Greeter first = demo.iterator().next();
        System.out.println("找到的服务提供者 -> " + first.greet());
        System.out.println("提供者类名 -> " + first.getClass().getName());

        section("iterator-basic");
        ServiceLoader<Greeter> loader = ServiceLoader.load(Greeter.class, providerLoader());
        System.out.println("第一次遍历 -> " + greetings(loader));
        System.out.println("第二次遍历（从缓存取）-> " + greetings(loader));
        List<Greeter> instances = new ArrayList<Greeter>();
        for (Greeter g : loader) {
            instances.add(g);
        }
        List<Greeter> again = new ArrayList<Greeter>();
        for (Greeter g : loader) {
            again.add(g);
        }
        System.out.println("两次迭代返回同一批实例 -> " + (instances.get(0) == again.get(0)));
        Iterator<Greeter> it = loader.iterator();
        it.next();
        try {
            it.remove();
        } catch (UnsupportedOperationException ex) {
            System.out.println("迭代器不支持 remove -> " + ex.getClass().getSimpleName());
        }
        ServiceLoader<Runnable> none = ServiceLoader.load(Runnable.class, providerLoader());
        System.out.println("没有声明文件的服务，迭代为空 -> " + !none.iterator().hasNext());

        section("load-basic");
        ServiceLoader<Greeter> byContext = ServiceLoader.load(Greeter.class);
        System.out.println("load(service) 用线程上下文类加载器，测试配置不可见，hasNext -> " + byContext.iterator().hasNext());
        ServiceLoader<Greeter> byLoader = ServiceLoader.load(Greeter.class, providerLoader());
        System.out.println("load(service, loader) -> " + greetings(byLoader));
        ServiceLoader<Greeter> byNullLoader = ServiceLoader.load(Greeter.class, (ClassLoader) null);
        System.out.println("loader 传 null 回退到系统类加载器，hasNext -> " + byNullLoader.iterator().hasNext());
        try {
            ServiceLoader.load(null);
        } catch (NullPointerException ex) {
            System.out.println("service 为 null -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }

        section("loadInstalled-basic");
        ServiceLoader<Greeter> installed = ServiceLoader.loadInstalled(Greeter.class);
        System.out.println("loadInstalled(service) -> " + installed);
        System.out.println("只找已安装提供者，忽略类路径配置，hasNext -> " + installed.iterator().hasNext());
        try {
            ServiceLoader.loadInstalled(null);
        } catch (NullPointerException ex) {
            System.out.println("service 为 null -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
        }

        section("reload-basic");
        ServiceLoader<Greeter> reloaded = ServiceLoader.load(Greeter.class, providerLoader());
        Iterator<Greeter> firstIt = reloaded.iterator();
        Greeter a = firstIt.next();
        Greeter b = firstIt.next();
        System.out.println("加载顺序 -> " + a.greet() + "、" + b.greet());
        System.out.println("reload 前再次遍历命中缓存 -> " + (reloaded.iterator().next() == a));
        reloaded.reload();
        Iterator<Greeter> secondIt = reloaded.iterator();
        Greeter c = secondIt.next();
        Greeter d = secondIt.next();
        System.out.println("reload 后重新实例化 -> " + (c != a) + "，" + (d != b));
        System.out.println("重新加载的内容不变 -> " + c.greet() + "、" + d.greet());

        section("toString-basic");
        ServiceLoader<Greeter> named = ServiceLoader.load(Greeter.class, providerLoader());
        System.out.println(named.toString());
        System.out.println("格式为 java.util.ServiceLoader[服务类型名] -> "
                + named.toString().equals("java.util.ServiceLoader[" + Greeter.class.getName() + "]"));
    }
}
