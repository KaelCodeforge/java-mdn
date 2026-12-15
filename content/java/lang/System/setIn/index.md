---
title: setIn()
compat: java.lang.System#setIn
generated: true
---

# setIn()

`System` 的 `setIn` 是静态方法，接收 1 个参数。

```java
public static void setIn(java.io.InputStream in)
```

> 规范原文：Reassigns the "standard" input stream. First, if there is a security manager, its checkPermission method is called with a RuntimePermission("setIO") permission to see if it's ok to reassign the "standard" input stream

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>in</code></dt>
<dd>the new standard input stream</dd>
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

{{Compat java.lang.System#setIn}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员