---
title: getResourceAsStream()
compat: java.lang.ClassLoader#getResourceAsStream
---

# getResourceAsStream()

```java
public InputStream getResourceAsStream(String name)
```

## 描述

`ClassLoader` 的 **`getResourceAsStream`** 找到指定资源并打开输入流，方便直接读取资源内容。它的查找顺序与 `getResource` 完全相同：先父加载器，再 `findResource`。

实现上先调用 `getResource(name)` 拿到 `URL`，再打开流；如果资源不存在或打开流时发生 I/O 异常，都返回 `null` 而不抛异常。调用方负责关闭返回的流。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，用 <code>/</code> 分隔，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回用于读取资源的 `InputStream`；资源找不到（或打开失败）时返回 `null`。

## 示例

**读取 classpath 上的资源流，不存在时返回 `null`**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getResourceAsStream-basic -->
```java
InputStream stream = system.getResourceAsStream("ClassLoaderJob037.class");
byte[] fromStream = readAll(stream);
System.out.println("读到的流非空：" + (fromStream.length == classBytes.length) + "，与原始字节一致：" + Arrays.equals(fromStream, classBytes));
// => 读到的流非空：true，与原始字节一致：true
System.out.println("不存在的资源返回：" + system.getResourceAsStream("no/such/resource.txt"));
// => 不存在的资源返回：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getResourceAsStream}}

## 参见

- {{Jref java.lang.ClassLoader#getResource}} —— 本方法内部使用同样的查找顺序
- {{Jref java.lang.ClassLoader#getSystemResourceAsStream}} —— 从系统类加载器路径打开流
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
