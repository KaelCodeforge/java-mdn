---
title: range()
compat: java.util.EnumSet#range
generated: true
---

# range()

`EnumSet` 的 `range` 是静态方法，接收 2 个参数，返回 `EnumSet<E>`。

```java
public static EnumSet<E> range(E, E)
```

> 规范原文：Creates an enum set initially containing all of the elements in the range defined by the two specified endpoints. The returned set will contain the endpoints themselves, which may be identical but must not be out of order

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>The class of the parameter elements and of the set</dd>
<dt><code>from</code></dt>
<dd>the first element in the range</dd>
<dt><code>to</code></dt>
<dd>the last element in the range</dd>
</dl>

## 返回值

an enum set initially containing all of the elements in the range defined by the two specified endpoints

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if from or to are null | `NullPointerException` |
| if from.compareTo(to) &gt; 0 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumSet#range}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumSet#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumSet`](../index.md) —— 这个类型的全部成员