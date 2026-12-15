---
title: compareUnsigned()
compat: java.lang.Long#compareUnsigned
generated: true
---

# compareUnsigned()

`Long` 的 `compareUnsigned` 是静态方法，接收 2 个参数，返回 `int`。

```java
public static int compareUnsigned(long value, long other)
```

> 规范原文：Compares two long values numerically treating the values as unsigned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the first long to compare</dd>
<dt><code>other</code></dt>
<dd>the second long to compare</dd>
</dl>

## 返回值

the value 0 if x == y; a value less than 0 if x &lt; y as unsigned values; and a value greater than 0 if x &gt; y as unsigned values

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#compareUnsigned}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员