---
title: findResource()
compat: java.lang.ClassLoader#findResource
---

# findResource()

```java
protected URL findResource(String name)
```

## 描述

`ClassLoader` 的 **`findResource`** 在当前类加载器自己的位置查找资源，返回可读取该资源的 `URL`。类加载器实现应当重写这个方法来指定去哪里找资源；默认实现直接返回 `null`。

`getResource` 会先在父加载器里查找，找不到时才调用本方法。因此通常不直接调用 `findResource`，而是通过 `getResource` 走完整的委派查找。资源名是 `/` 分隔的路径名，不区分相对位置之外的语义。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回指向资源的 `URL` 对象；默认实现或找不到资源时返回 `null`。

## 示例

**默认返回 `null`，重写后返回资源 URL**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#findResource-basic -->
```java
DemoLoader resBase = new DemoLoader(null);
System.out.println("默认 findResource 返回：" + resBase.findResourcePublic("demo.txt"));
// => 默认 findResource 返回：null
ResourceLoader resOverride = new ResourceLoader(new URL("file:/demo/res.txt"));
System.out.println("重写 findResource 返回：" + resOverride.findResourcePublic("demo.txt").getPath());
// => 重写 findResource 返回：/demo/res.txt
System.out.println("未命中返回：" + resOverride.findResourcePublic("other.txt"));
// => 未命中返回：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#findResource}}

## 参见

- {{Jref java.lang.ClassLoader#getResource}} —— 先委派父加载器，再回退到 `findResource`
- {{Jref java.lang.ClassLoader#findResources}} —— 查找同名资源的全部出现位置
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
