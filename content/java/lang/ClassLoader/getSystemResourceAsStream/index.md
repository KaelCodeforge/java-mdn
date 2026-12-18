---
title: getSystemResourceAsStream()
compat: java.lang.ClassLoader#getSystemResourceAsStream
---

# getSystemResourceAsStream()

```java
public static InputStream getSystemResourceAsStream(String name)
```

## 描述

`ClassLoader` 的 **`getSystemResourceAsStream`** 从加载类所用的搜索路径中打开指定名字的资源，返回用于读取的输入流。它通过系统类加载器定位资源（见 `getSystemClassLoader`），等价于对 `getSystemResource(name)` 的结果打开流。

资源不存在或打开流时发生 I/O 异常，都会返回 `null` 而不抛出异常；调用方负责关闭返回的流。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，用 <code>/</code> 分隔，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回用于读取资源的 `InputStream`；资源找不到（或打开失败）时返回 `null`。

## 示例

**读取系统路径上的资源流**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getSystemResourceAsStream-basic -->
```java
InputStream sysStream = ClassLoader.getSystemResourceAsStream("ClassLoaderJob037.class");
byte[] sysBytes = readAll(sysStream);
System.out.println("系统资源流字节数一致：" + (sysBytes.length == classBytes.length));
// => 系统资源流字节数一致：true
System.out.println("不存在的系统资源流返回：" + ClassLoader.getSystemResourceAsStream("no/such/resource.txt"));
// => 不存在的系统资源流返回：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemResourceAsStream}}

## 参见

- {{Jref java.lang.ClassLoader#getSystemResource}} —— 先拿到资源 URL
- {{Jref java.lang.ClassLoader#getResourceAsStream}} —— 通过普通类加载器打开流
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
