---
title: findResources()
compat: java.lang.ClassLoader#findResources
---

# findResources()

```java
protected Enumeration<URL> findResources(String name)
```

## 描述

`ClassLoader` 的 **`findResources`** 返回一个枚举，列出当前类加载器能提供的所有同名资源的 `URL`。类加载器实现应当重写它来指定资源从哪里加载；默认实现返回空枚举。

一个资源名可能在多个位置重复出现，`findResources` 负责枚举本加载器范围内的全部结果；`getResources` 会把它和父加载器的结果合并后一起返回。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回 `Enumeration<URL>`，每一项指向一个同名资源；默认实现返回空枚举，没有任何结果时枚举也不为 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 查找资源时发生 I/O 错误 | `IOException` |

## 示例

**默认返回空枚举，重写后返回匹配的资源**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#findResources-basic -->
```java
DemoLoader findResBase = new DemoLoader(null);
System.out.println("默认 findResources 没有元素：" + !findResBase.findResourcesPublic("demo.txt").hasMoreElements());
// => 默认 findResources 没有元素：true
ResourceLoader findResOverride = new ResourceLoader(new URL("file:/demo/res.txt"));
System.out.println("重写返回第一个：" + findResOverride.findResourcesPublic("demo.txt").nextElement().getPath());
// => 重写返回第一个：/demo/res.txt
System.out.println("未命中为空：" + !findResOverride.findResourcesPublic("other.txt").hasMoreElements());
// => 未命中为空：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#findResources}}

## 参见

- {{Jref java.lang.ClassLoader#getResources}} —— 合并父加载器与本加载器的结果
- {{Jref java.lang.ClassLoader#findResource}} —— 只取一个资源
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
