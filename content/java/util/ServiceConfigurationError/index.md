---
title: ServiceConfigurationError
compat: java.util.ServiceConfigurationError
---

# ServiceConfigurationError

**`ServiceConfigurationError`** 是在加载服务提供者出错时抛出的错误，用来报告提供服务者配置文件或提供者类本身的缺陷。

```java
public class ServiceConfigurationError extends Error
```

## 描述

当加载服务提供者（`ServiceLoader`）的过程中出现问题时会抛出本错误。官方列出以下会触发它的情形：

- 提供者配置文件的格式违反 `ServiceLoader` 规范；
- 读取提供者配置文件时发生 `IOException`；
- 提供者配置文件中指定的具体提供者类找不到；
- 提供者配置文件中的具体提供者类不是服务类的子类型；
- 具体提供者类无法实例化；
- 其他种类的错误。

**属于 `Error`。** 它直接继承自 `Error`，而不是 `Exception` 或 `RuntimeException`：这表示问题的根源在于服务配置或运行环境有缺陷，而不是调用代码可以恢复的普通异常。它是非受检的，方法签名不需要声明 `throws`；不过应用在调用 `ServiceLoader` 加载提供者时，如果希望优雅降级，仍然可以 `catch (ServiceConfigurationError e)`。

**消息与原因。** 两个构造器分别接收详细消息，以及详细消息加原始原因。`getMessage()` 返回传入的消息，字符串为 `null` 时没有消息；`getCause()` 返回构造时传入的原因。

**构造对象。** 详见 [`ServiceConfigurationError(...)`](constructors/index.md)。

## 示例

**构造错误对象并查看层次关系**

<!-- doctest java/util/ServiceConfigurationError/ServiceConfigurationErrorDemo.java#class-overview -->
```java
ServiceConfigurationError error =
        new ServiceConfigurationError("Provider com.example.Missing not found");
System.out.println("getMessage() -> " + error.getMessage());
// => getMessage() -> Provider com.example.Missing not found
System.out.println("getCause()   -> " + error.getCause());
// => getCause()   -> null
System.out.println("是 Error -> " + (error instanceof Error));
// => 是 Error -> true
System.out.println("是 RuntimeException -> " + RuntimeException.class.isInstance(error));
// => 是 RuntimeException -> false
System.out.println("toString()   -> " + error);
// => toString()   -> java.util.ServiceConfigurationError: Provider com.example.Missing not found
```
<!-- /doctest -->

**`ServiceLoader` 加载不存在的提供者类时抛出本错误**

<!-- doctest java/util/ServiceConfigurationError/ServiceConfigurationErrorDemo.java#service-loader-missing-provider -->
```java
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
// => 加载不存在的提供者类抛出 -> java.util.ServiceConfigurationError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> java.lang.Runnable: Provider com.example.MissingProvider not found
}
```
<!-- /doctest -->

{{Members java.util.ServiceConfigurationError}}

## 版本兼容性

{{Compat java.util.ServiceConfigurationError}}

{{MemberCompat java.util.ServiceConfigurationError}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`ServiceLoader`](../ServiceLoader/index.md)：加载服务提供者、抛出本错误的类
- {{Jref java.util.ServiceLoader#iterator}}：遍历提供者时可能抛出本错误
- [`ServiceConfigurationError(...)`](constructors/index.md)：本类的两个构造器
