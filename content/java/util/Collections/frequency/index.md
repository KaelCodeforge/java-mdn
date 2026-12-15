---
title: frequency()
compat: java.util.Collections#frequency
generated: true
---

# frequency()

`Collections` 的 `frequency` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int frequency(java.util.Collection<?> collection, Object object)
```

> 规范原文：Returns the number of elements in the specified collection equal to the specified object. More formally, returns the number of elements e in the collection such that (o == null ? e == null : o.equals(e))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>the collection in which to determine the frequency of o</dd>
<dt><code>object</code></dt>
<dd>the object whose frequency is to be determined</dd>
</dl>

## 返回值

the number of elements in c equal to o

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if c is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#frequency}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员