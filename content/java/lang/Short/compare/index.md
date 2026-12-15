---
title: compare()
compat: java.lang.Short#compare
generated: true
---

# compare()

`Short` 的 `compare` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int compare(short value, short other)
```

> 规范原文：Compares two short values numerically. The value returned is identical to what would be returned by: &lt;pre&gt; Short.valueOf(x).compareTo(Short.valueOf(y)) &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the first short to compare</dd>
<dt><code>other</code></dt>
<dd>the second short to compare</dd>
</dl>

## 返回值

the value 0 if x == y; a value less than 0 if x &lt; y; and a value greater than 0 if x &gt; y

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#compare}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compareTo}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员