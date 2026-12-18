---
title: getSystemResource()
compat: java.lang.ClassLoader#getSystemResource
---

# getSystemResource()

```java
public static URL getSystemResource(String name)
```

## 描述

`ClassLoader` 的 **`getSystemResource`** 在加载类所用的搜索路径中按名字查找资源，返回可读取它的 `URL`。它通过系统类加载器定位资源（见 `getSystemClassLoader`）；系统类加载器为 `null` 时退回引导类加载器路径。

资源名同样是 `/` 分隔的路径名。这个方法等价于对系统类加载器调用 `getResource(name)`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，用 <code>/</code> 分隔，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回用于读取资源的 `URL` 对象；资源找不到时返回 `null`。

## 示例

**通过系统路径查找资源**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getSystemResource-basic -->
```java
URL sysUrl = ClassLoader.getSystemResource("ClassLoaderJob037.class");
System.out.println("系统资源非 null：" + (sysUrl != null)
        + "，文件名：" + new File(sysUrl.getFile()).getName());
// => 系统资源非 null：true，文件名：ClassLoaderJob037.class
System.out.println("不存在的系统资源返回：" + ClassLoader.getSystemResource("no/such/resource.txt"));
// => 不存在的系统资源返回：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemResource}}

## 参见

- {{Jref java.lang.ClassLoader#getSystemClassLoader}} —— 本方法内部使用的系统类加载器
- {{Jref java.lang.ClassLoader#getSystemResources}} —— 查找全部同名资源
- {{Jref java.lang.ClassLoader#getSystemResourceAsStream}} —— 直接打开输入流
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
