---
title: getPackage()
compat: java.lang.ClassLoader#getPackage
---

# getPackage()

```java
protected Package getPackage(String name)
```

## 描述

`ClassLoader` 的 **`getPackage`** 按名字查找由当前类加载器或其任意祖先加载器定义的包。先查本加载器的包表，找不到就沿父加载器链向上找；父加载器为 `null` 时查系统包。

找到的来自祖先加载器的包会缓存到当前加载器的包表中，后续查询直接命中。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>包名，例如 <code>demo.pkg</code>。</dd>
</dl>

## 返回值

返回与给定名字对应的 `Package` 对象；当前加载器及其祖先都没有定义这个包时返回 `null`。

## 示例

**查询已定义与未定义的包**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getPackage-basic -->
```java
DemoLoader getPkgLoader = new DemoLoader(null);
getPkgLoader.definePackagePublic("demo.pkg", "SpecTitle", "1.0", "SpecVendor",
        "ImplTitle", "1.0", "ImplVendor", null);
System.out.println("已定义的包：" + getPkgLoader.getPackagePublic("demo.pkg").getName());
// => 已定义的包：demo.pkg
System.out.println("未定义的包：" + getPkgLoader.getPackagePublic("demo.none"));
// => 未定义的包：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getPackage}}

## 参见

- {{Jref java.lang.ClassLoader#definePackage}} —— 定义一个新包
- {{Jref java.lang.ClassLoader#getPackages}} —— 一次取出全部包
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
