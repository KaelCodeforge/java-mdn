---
title: compareTo()
compat: java.lang.Double#compareTo
generated: true
---

# compareTo()

`Double` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(Double anotherDouble)
```

> 规范原文：Compares two Double objects numerically. There are two ways in which comparisons performed by this method differ from those performed by the Java language numerical comparison operators (&lt;, &lt;=, ==, &gt;=, &gt;) when applied to primitive double values: &lt;ul&gt;&lt;li&gt; Double.NaN is considered by this method to be equal to itself and greater than all other double values (including Double.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherDouble</code></dt>
<dd>the Double to be compared</dd>
</dl>

## 返回值

the value 0 if anotherDouble is numerically equal to this Double; a value less than 0 if this Double is numerically less than anotherDouble; and a value greater than 0 if this Double is numerically greater than anotherDouble

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#compareTo}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员