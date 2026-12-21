---
title: setContextClassLoader()
compat: java.lang.Thread#setContextClassLoader
---

# setContextClassLoader()

```java
public void setContextClassLoader(ClassLoader classLoader)
```

## 描述

设置该线程的上下文类加载器（context ClassLoader）。上下文类加载器可以在线程创建时设置，使线程的创建者能够通过 `getContextClassLoader` 为该线程中运行的代码提供合适的类加载器，用来加载类和资源。

## 参数

<dl class="api-list">
<dt><code>classLoader</code></dt>
<dd>该线程的上下文类加载器；传入 <code>null</code> 表示使用系统类加载器（若不存在则使用引导类加载器）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权设置该线程的上下文类加载器 | `SecurityException` |

存在安全管理器时，会以 `RuntimePermission("setContextClassLoader")` 调用其 `checkPermission` 进行检查。

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#setContextClassLoader-basic -->
```java
ClassLoader original = Thread.currentThread().getContextClassLoader();
Thread clDemo = new Thread(() -> {}, "cl-demo");
System.out.println("新线程默认继承当前线程的上下文类加载器 -> " + (clDemo.getContextClassLoader() == original));
// => 新线程默认继承当前线程的上下文类加载器 -> true
clDemo.setContextClassLoader(null);
System.out.println("设为 null 后 getContextClassLoader() -> " + clDemo.getContextClassLoader());
// => 设为 null 后 getContextClassLoader() -> null
clDemo.setContextClassLoader(original);
System.out.println("恢复后与原加载器相同 -> " + (clDemo.getContextClassLoader() == original));
// => 恢复后与原加载器相同 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#setContextClassLoader}}

## 参见

- {{Jref java.lang.Thread#getContextClassLoader}}：读取上下文的类加载器
- [`Thread`](../index.md)：这个类型的全部成员
