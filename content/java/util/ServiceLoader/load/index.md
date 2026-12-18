---
title: load()
compat: java.util.ServiceLoader#load
---

# load()

```java
public static ServiceLoader<S> load(Class<S> service)
public static ServiceLoader<S> load(Class<S> service, ClassLoader loader)
```

## 描述

`load` 是创建 `ServiceLoader` 的静态工厂方法：为给定的服务类型创建一个新的服务加载器，可以用当前线程的上下文类加载器，也可以显式指定类加载器。

单参数形式等价于：

```java
ServiceLoader.load(service, Thread.currentThread().getContextClassLoader())
```

双参数形式的 `loader` 用于加载提供者配置文件和提供者类；传入 `null` 时，使用系统类加载器（若系统类加载器不可用，则使用引导类加载器）。

## 参数

<dl class="api-list">
<dt><code>service</code></dt>
<dd>代表服务的接口或抽象类。</dd>
<dt><code>loader</code></dt>
<dd>用来加载提供者配置文件和提供者类的类加载器；传 <code>null</code> 表示使用系统类加载器（若没有则使用引导类加载器）。</dd>
</dl>

## 返回值

返回一个新的 `ServiceLoader<S>` 实例。每次调用都会创建新的加载器对象，而不是共享缓存；同一个加载器内部才会缓存已经加载的提供者。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `service` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ServiceLoader/ServiceLoaderBasics.java#load-basic -->
```java
ServiceLoader<Greeter> byContext = ServiceLoader.load(Greeter.class);
System.out.println("load(service) 用线程上下文类加载器，测试配置不可见，hasNext -> " + byContext.iterator().hasNext());
// => load(service) 用线程上下文类加载器，测试配置不可见，hasNext -> false
ServiceLoader<Greeter> byLoader = ServiceLoader.load(Greeter.class, providerLoader());
System.out.println("load(service, loader) -> " + greetings(byLoader));
// => load(service, loader) -> [hello, bonjour]
ServiceLoader<Greeter> byNullLoader = ServiceLoader.load(Greeter.class, (ClassLoader) null);
System.out.println("loader 传 null 回退到系统类加载器，hasNext -> " + byNullLoader.iterator().hasNext());
// => loader 传 null 回退到系统类加载器，hasNext -> false
try {
    ServiceLoader.load(null);
} catch (NullPointerException ex) {
    System.out.println("service 为 null -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => service 为 null -> NullPointerException：Service interface cannot be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ServiceLoader#load-Class, java.util.ServiceLoader#load-Class-ClassLoader}}

## 参见

- {{Jref java.util.ServiceLoader#iterator}} —— 遍历加载到的提供者
- {{Jref java.util.ServiceLoader#loadInstalled}} —— 只用已安装的扩展提供者
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员
