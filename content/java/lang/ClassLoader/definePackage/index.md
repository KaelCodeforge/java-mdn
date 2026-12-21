---
title: definePackage()
compat: java.lang.ClassLoader#definePackage
---

# definePackage()

```java
protected Package definePackage(String name, String specTitle, String specVersion, String specVendor, String implTitle, String implVersion, String implVendor, java.net.URL sealBase)
```

## 描述

`ClassLoader` 的 **`definePackage`** 在当前类加载器中按名字定义一个包，让类加载器能为自己的类登记包信息（规范标题、版本、厂商、是否密封等）。

包必须在类被定义**之前**创建，且同一个类加载器内的包名必须唯一，一旦创建就不能重新定义或修改。如果当前加载器或它的祖先加载器里已经存在同名包，会抛 `IllegalArgumentException`。`sealBase` 非 `null` 表示该包相对于这个代码源 URL 密封，否则不密封。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>包名，例如 <code>demo.pkg</code>。</dd>
<dt><code>specTitle</code></dt>
<dd>规范的标题。</dd>
<dt><code>specVersion</code></dt>
<dd>规范的版本号。</dd>
<dt><code>specVendor</code></dt>
<dd>规范的发布厂商。</dd>
<dt><code>implTitle</code></dt>
<dd>实现的标题。</dd>
<dt><code>implVersion</code></dt>
<dd>实现的版本号。</dd>
<dt><code>implVendor</code></dt>
<dd>实现的发布厂商。</dd>
<dt><code>sealBase</code></dt>
<dd>非 <code>null</code> 时该包相对于给定代码源 <code>URL</code> 密封；传 <code>null</code> 表示不密封。</dd>
</dl>

## 返回值

返回新定义的 `Package` 对象；它不是原对象本身。该 `Package` 同时被登记进当前类加载器的包表，之后可通过 `getPackage` 查到。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 包名与当前类加载器或其祖先中已有的包重名 | `IllegalArgumentException` |

## 示例

**定义包及重复定义时的异常**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#definePackage-basic -->
```java
DemoLoader pkgLoader = new DemoLoader(null);
Package pkg = pkgLoader.definePackagePublic("demo.pkg", "SpecTitle", "1.0", "SpecVendor",
        "ImplTitle", "1.0", "ImplVendor", null);
System.out.println("包名：" + pkg.getName() + "，spec：" + pkg.getSpecificationTitle()
        + " " + pkg.getSpecificationVersion() + "，实现者：" + pkg.getImplementationVendor()
        + "，密封：" + pkg.isSealed());
// => 包名：demo.pkg，spec：SpecTitle 1.0，实现者：ImplVendor，密封：false
try {
    pkgLoader.definePackagePublic("demo.pkg", null, null, null, null, null, null, null);
} catch (IllegalArgumentException e) {
    System.out.println("重复定义抛：" + e.getClass().getSimpleName());
// => 重复定义抛：IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#definePackage}}

## 参见

- {{Jref java.lang.ClassLoader#getPackage}} —— 按名字查询已定义的包
- {{Jref java.lang.ClassLoader#getPackages}} —— 列出所有包
- {{Jref java.lang.ClassLoader#defineClass}} —— 定义属于这个包的类
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
