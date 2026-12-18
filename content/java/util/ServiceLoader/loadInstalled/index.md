---
title: loadInstalled()
compat: java.util.ServiceLoader#loadInstalled
---

# loadInstalled()

```java
public static ServiceLoader<S> loadInstalled(Class<S> service)
```

## 描述

`loadInstalled` 为给定服务类型创建一个使用**扩展类加载器**的服务加载器，只查找已安装到当前虚拟机中的提供者。

它会找到扩展类加载器（记作 `extClassLoader`），然后返回 `ServiceLoader.load(service, extClassLoader)`。如果找不到扩展类加载器，就用系统类加载器；如果没有系统类加载器，就用引导类加载器。这个方法是给「只想要已安装提供者」的场景设计的：结果只会发现和加载已安装到当前 Java 虚拟机里的提供者，应用类路径上的提供者会被忽略。

## 参数

<dl class="api-list">
<dt><code>service</code></dt>
<dd>代表服务的接口或抽象类。</dd>
</dl>

## 返回值

返回一个新的 `ServiceLoader<S>` 实例，其类加载器只覆盖已安装的扩展提供者，不包含应用类路径。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `service` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ServiceLoader/ServiceLoaderBasics.java#loadInstalled-basic -->
```java
ServiceLoader<Greeter> installed = ServiceLoader.loadInstalled(Greeter.class);
System.out.println("loadInstalled(service) -> " + installed);
// => loadInstalled(service) -> java.util.ServiceLoader[ServiceLoaderBasics$Greeter]
System.out.println("只找已安装提供者，忽略类路径配置，hasNext -> " + installed.iterator().hasNext());
// => 只找已安装提供者，忽略类路径配置，hasNext -> false
try {
    ServiceLoader.loadInstalled(null);
} catch (NullPointerException ex) {
    System.out.println("service 为 null -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage());
// => service 为 null -> NullPointerException：Service interface cannot be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ServiceLoader#loadInstalled}}

## 参见

- {{Jref java.util.ServiceLoader#load-Class}} —— 指定类加载器创建服务加载器
- {{Jref java.util.ServiceLoader#iterator}} —— 遍历加载到的提供者
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员
