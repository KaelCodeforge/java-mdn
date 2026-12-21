---
title: ClassLoader(...)
compat: java.lang.ClassLoader#constructors
---

# ClassLoader(...)

```java
protected ClassLoader()
protected ClassLoader(ClassLoader parent)
```

## 描述

`ClassLoader` 的构造器是 `protected` 的，只会被 `ClassLoader` 的子类调用。无参构造器把系统类加载器设为父加载器；带参数的构造器允许显式指定父加载器，用于定制委派链。

- `ClassLoader()`：以 `getSystemClassLoader()` 返回的类加载器作为父加载器。通常应用启动时使用的就是它。
- `ClassLoader(ClassLoader parent)`：以指定的 `parent` 作为委派父加载器。传入 `null` 时，委派到虚拟机内置的引导类加载器（bootstrap class loader）。

两个构造器都会在存在安全管理器时调用其 `checkCreateClassLoader` 方法，检查是否允许创建新的类加载器。

## 参数

<dl class="api-list">
<dt><code>parent</code></dt>
<dd>仅 <code>ClassLoader(ClassLoader)</code> 使用：委派的父类加载器；传 <code>null</code> 表示由虚拟机内置的引导类加载器充当父级。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器且其 `checkCreateClassLoader` 不允许创建新的类加载器 | `SecurityException` |

## 示例

**通过子类构造器创建加载器**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#constructors-basic -->
```java
DemoLoader withDefaultParent = new DemoLoader();
System.out.println("无参构造器的父加载器是系统加载器："
        + (withDefaultParent.getParent() == ClassLoader.getSystemClassLoader()));
// => 无参构造器的父加载器是系统加载器：true
DemoLoader withNullParent = new DemoLoader(null);
System.out.println("指定 parent 为 null 时 getParent：" + withNullParent.getParent());
// => 指定 parent 为 null 时 getParent：null
DemoLoader withSystemParent = new DemoLoader(ClassLoader.getSystemClassLoader());
System.out.println("指定系统加载器为 parent：" + (withSystemParent.getParent() == ClassLoader.getSystemClassLoader()));
// => 指定系统加载器为 parent：true
```
<!-- /doctest -->

无参构造器的父加载器就是系统类加载器；显式传 `null` 则 `getParent()` 返回 `null`。

## 版本兼容性

{{Compat java.lang.ClassLoader#ClassLoader, java.lang.ClassLoader#ClassLoader-ClassLoader}}

## 参见

- {{Jref java.lang.ClassLoader#getParent}} —— 读取创建时确定的父加载器
- {{Jref java.lang.ClassLoader#getSystemClassLoader}} —— 无参构造器默认使用的父加载器
- {{Jref java.lang.ClassLoader#loadClass}} —— 基于委派链的类加载入口
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
