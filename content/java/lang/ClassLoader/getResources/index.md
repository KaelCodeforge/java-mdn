---
title: getResources()
compat: java.lang.ClassLoader#getResources
---

# getResources()

```java
public Enumeration<URL> getResources(String name)
```

## 描述

`ClassLoader` 的 **`getResources`** 查找所有给定名字的资源，返回 `URL` 的枚举。和 `getResource` 只取一个结果不同，它会把父加载器（或引导类加载器路径）的结果与当前加载器 `findResources` 的结果按顺序合并起来。

搜索顺序与 `getResource` 一致：父加载器优先。重写本方法时，官方建议让委派行为与 `getResource` 保持一致，确保枚举的第一个元素就是 `getResource` 返回的那个资源。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，用 <code>/</code> 分隔，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回 `Enumeration<URL>`，每个元素对应一个同名资源；找不到任何资源时返回空枚举，加载器无权访问的资源不会出现在结果里。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 查找时发生 I/O 错误 | `IOException` |

## 示例

**枚举 classpath 上的全部同名资源**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getResources-basic -->
```java
Enumeration<URL> resources = system.getResources("ClassLoaderJob037.class");
List<String> files = new ArrayList<>();
while (resources.hasMoreElements()) {
    files.add(new File(resources.nextElement().getFile()).getName());
}
System.out.println("找到的资源个数：" + files.size() + "，第一个：" + files.get(0));
// => 找到的资源个数：1，第一个：ClassLoaderJob037.class
System.out.println("不存在的资源枚举为空：" + !system.getResources("no/such/resource.txt").hasMoreElements());
// => 不存在的资源枚举为空：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getResources}}

## 参见

- {{Jref java.lang.ClassLoader#getResource}} —— 只返回一个资源
- {{Jref java.lang.ClassLoader#findResources}} —— 当前加载器自己的资源枚举
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
