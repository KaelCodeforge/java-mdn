---
title: compare()
compat: java.lang.Boolean#compare
generated: true
---

# compare()

`Boolean` 的 `compare` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int compare(boolean value, boolean other)
```

> 规范原文：Compares two boolean values. The value returned is identical to what would be returned by: &lt;pre&gt; Boolean.valueOf(x).compareTo(Boolean.valueOf(y)) &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the first boolean to compare</dd>
<dt><code>other</code></dt>
<dd>the second boolean to compare</dd>
</dl>

## 返回值

the value 0 if x == y; a value less than 0 if !x && y; and a value greater than 0 if x && !y

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#compare}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compareTo}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员