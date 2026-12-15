---
title: setOut()
compat: java.lang.System#setOut
generated: true
---

# setOut()

`System` 的 `setOut` 是静态方法，接收 1 个参数。

```java
public static void setOut(java.io.PrintStream out)
```

> 规范原文：Reassigns the "standard" output stream. First, if there is a security manager, its checkPermission method is called with a RuntimePermission("setIO") permission to see if it's ok to reassign the "standard" output stream

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>out</code></dt>
<dd>the new standard output stream</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method doesn't al… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#setOut}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员