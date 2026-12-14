---
title: copyOf()
compat: java.util.EnumSet#copyOf
generated: true
---

# copyOf()

`EnumSet` 的 `copyOf` 是静态方法，接收 1 个参数，返回 `EnumSet<E>`，共 2 个重载。

```java
public static EnumSet<E> copyOf(java.util.Collection<E>)
public static EnumSet<E> copyOf(java.util.EnumSet<E>)
```

> 规范原文：Creates an enum set initialized from the specified collection. If the specified collection is an EnumSet instance, this static factory method behaves identically to #copyOf(EnumSet). Otherwise, the specified collection must contain at least one element (in order to determine the new enum set's element type)

> 其余重载：Adds all of the elements from the appropriate enum type to this enum set, which is empty prior to the call

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>The class of the elements in the collection</dd>
<dt><code>c</code></dt>
<dd>the collection from which to initialize this enum set</dd>
</dl>

## 返回值

An enum set initialized from the given collection

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if c is not an EnumSet instance and contains no elements | `IllegalArgumentException` |
| if c is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumSet#copyOf-Collection, java.util.EnumSet#copyOf-EnumSet}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumSet#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumSet`](../index.md) —— 这个类型的全部成员