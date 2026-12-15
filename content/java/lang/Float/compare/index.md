---
title: compare()
compat: java.lang.Float#compare
generated: true
---

# compare()

`Float` 的 `compare` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int compare(float value, float other)
```

> 规范原文：Compares the two specified float values. The sign of the integer value returned is the same as that of the integer that would be returned by the call: &lt;pre&gt; new Float(f1).compareTo(new Float(f2)) &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the first float to compare</dd>
<dt><code>other</code></dt>
<dd>the second float to compare</dd>
</dl>

## 返回值

the value 0 if f1 is numerically equal to f2; a value less than 0 if f1 is numerically less than f2; and a value greater than 0 if f1 is numerically greater than f2

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#compare}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compareTo}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员