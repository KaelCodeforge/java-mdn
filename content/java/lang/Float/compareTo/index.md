---
title: compareTo()
compat: java.lang.Float#compareTo
generated: true
---

# compareTo()

`Float` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(Float anotherFloat)
```

> 规范原文：Compares two Float objects numerically. There are two ways in which comparisons performed by this method differ from those performed by the Java language numerical comparison operators (&lt;, &lt;=, ==, &gt;=, &gt;) when applied to primitive float values: &lt;ul&gt;&lt;li&gt; Float.NaN is considered by this method to be equal to itself and greater than all other float values (including Float.POSIT…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherFloat</code></dt>
<dd>the Float to be compared</dd>
</dl>

## 返回值

the value 0 if anotherFloat is numerically equal to this Float; a value less than 0 if this Float is numerically less than anotherFloat; and a value greater than 0 if this Float is numerically greater than anotherFloat

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#compareTo}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compare}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员