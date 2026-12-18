import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Collections;
import java.util.Enumeration;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/** ServiceConfigurationError：构造器与 ServiceLoader 加载提供者出错时的表现。 */
public class ServiceConfigurationErrorDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        ServiceConfigurationError error =
                new ServiceConfigurationError("Provider com.example.Missing not found");
        System.out.println("getMessage() -> " + error.getMessage());
        System.out.println("getCause()   -> " + error.getCause());
        System.out.println("是 Error -> " + (error instanceof Error));
        System.out.println("是 RuntimeException -> " + RuntimeException.class.isInstance(error));
        System.out.println("toString()   -> " + error);

        section("constructors-message");
        ServiceConfigurationError withMessage = new ServiceConfigurationError("提供者配置格式有误");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());

        section("constructors-message-cause");
        Throwable root = new ClassNotFoundException("com.example.MissingProvider");
        ServiceConfigurationError withCause =
                new ServiceConfigurationError("提供者类找不到", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() 是同一个对象 -> " + (withCause.getCause() == root));

        section("constructors-nulls");
        ServiceConfigurationError nullMessage = new ServiceConfigurationError(null);
        System.out.println("msg 为 null 时 getMessage() -> " + nullMessage.getMessage());
        ServiceConfigurationError nullBoth = new ServiceConfigurationError(null, null);
        System.out.println("都为 null 时 getCause() -> " + nullBoth.getCause());

        section("service-loader-missing-provider");
        final byte[] config = "com.example.MissingProvider\n".getBytes("UTF-8");
        ClassLoader fakeLoader = new ClassLoader() {
            @Override
            public Enumeration<URL> getResources(final String name) throws IOException {
                if (!"META-INF/services/java.lang.Runnable".equals(name)) {
                    return Collections.enumeration(Collections.<URL>emptyList());
                }
                URL url = new URL("memory", "localhost", 0, "/provider", new URLStreamHandler() {
                    @Override
                    protected URLConnection openConnection(URL u) {
                        return new URLConnection(u) {
                            @Override
                            public void connect() {
                            }

                            @Override
                            public InputStream getInputStream() {
                                return new ByteArrayInputStream(config);
                            }
                        };
                    }
                });
                return Collections.enumeration(Collections.singletonList(url));
            }
        };
        ServiceLoader<Runnable> loader = ServiceLoader.load(Runnable.class, fakeLoader);
        try {
            loader.iterator().next();
        } catch (ServiceConfigurationError e) {
            System.out.println("加载不存在的提供者类抛出 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
