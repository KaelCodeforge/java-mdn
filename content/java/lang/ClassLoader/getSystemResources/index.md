---
title: getSystemResources()
compat: java.lang.ClassLoader#getSystemResources
---

# getSystemResources()

```java
public static Enumeration<URL> getSystemResources(String name)
```

## 描述

`ClassLoader` 的 **`getSystemResources`** 在加载类所用的搜索路径中查找所有指定名字的资源，返回 `URL` 对象的枚举。它通过系统类加载器定位资源（见 `getSystemClassLoader`）；搜索顺序与 `getSystemResource` 相同。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，用 <code>/</code> 分隔，例如 <code>config.properties</code>。</dd>
</dl>

## 返回值

返回资源 `URL` 对象的 `Enumeration`；没有任何匹配资源时返回空枚举。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 查找时发生 I/O 错误 | `IOException` |

## 示例

**枚举系统路径上的同名资源**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getSystemResources-basic -->
```java
Enumeration<URL> sysResources = ClassLoader.getSystemResources("ClassLoaderJob037.class");
int sysCount = 0;
while (sysResources.hasMoreElements()) {
    sysResources.nextElement();
    sysCount++;
}
System.out.println("系统资源枚举个数：" + sysCount);
// => 系统资源枚举个数：1
System.out.println("不存在的系统资源枚举为空："
        + !ClassLoader.getSystemResources("no/such/resource.txt").hasMoreElements());
// => 不存在的系统资源枚举为空：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemResources}}

## 参见

- {{Jref java.lang.ClassLoader#getSystemResource}} —— 只取一个系统资源
- {{Jref java.lang.ClassLoader#getResources}} —— 通过普通类加载器枚举资源
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
