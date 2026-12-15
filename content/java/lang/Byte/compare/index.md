---
title: compare()
compat: java.lang.Byte#compare
generated: true
---

# compare()

`Byte` 的 `compare` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int compare(byte value, byte other)
```

> 规范原文：Compares two byte values numerically. The value returned is identical to what would be returned by: &lt;pre&gt; Byte.valueOf(x).compareTo(Byte.valueOf(y)) &lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the first byte to compare</dd>
<dt><code>other</code></dt>
<dd>the second byte to compare</dd>
</dl>

## 返回值

the value 0 if x == y; a value less than 0 if x &lt; y; and a value greater than 0 if x &gt; y

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#compare}}

## 参见

- {{Jref java.lang.Byte#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Byte#compareTo}} —— 同类的方法，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员