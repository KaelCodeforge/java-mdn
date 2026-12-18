---
title: getResource()
compat: java.lang.ClassLoader#getResource
---

# getResource()

```java
public URL getResource(String name)
```

## 描述

`ClassLoader` 的 **`getResource`** 按资源名查找资源并返回可读取它的 `URL`。资源是图片、音频、文本等数据，类代码可以用与代码位置无关的方式访问。资源名是 `/` 分隔的路径名。

查找顺序是先**委派父类加载器**：父加载器非 `null` 时调用 `parent.getResource(name)`；父加载器为 `null` 时查找虚拟机内置的引导类加载器路径。父级找不到时，才调用当前加载器的 `findResource(name)`。

重写本方法时，官方建议让委派行为与 `getResources` 保持一致：`getResources` 返回的枚举的第一个元素应当就是 `getResource` 会返回的资源。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，用 <code>/</code> 分隔，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回用于读取资源的 `URL` 对象；资源找不到，或调用方没有足够权限访问该资源时返回 `null`。

## 示例

**查找当前 classpath 上的资源与自定义加载器的回退**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getResource-basic -->
```java
URL own = system.getResource("ClassLoaderJob037.class");
System.out.println("系统加载器找到自身 class 资源：" + (own != null)
        + "，文件名：" + new File(own.getFile()).getName());
// => 系统加载器找到自身 class 资源：true，文件名：ClassLoaderJob037.class
System.out.println("找不到的资源返回：" + system.getResource("no/such/resource.txt"));
// => 找不到的资源返回：null
ResourceLoader resourceLoader = new ResourceLoader(new URL("file:/demo/res.txt"));
System.out.println("找不到时回退到 findResource：" + resourceLoader.getResource("demo.txt").getPath());
// => 找不到时回退到 findResource：/demo/res.txt
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getResource}}

## 参见

- {{Jref java.lang.ClassLoader#findResource}} —— 父加载器找不到后由本加载器查找
- {{Jref java.lang.ClassLoader#getResourceAsStream}} —— 直接拿到读取资源的输入流
- {{Jref java.lang.ClassLoader#getResources}} —— 找出所有同名资源
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
