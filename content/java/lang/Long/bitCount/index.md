---
title: bitCount()
compat: java.lang.Long#bitCount
generated: true
---

# bitCount()

`Long` 的 `bitCount` 是静态方法，接收 1 个参数，返回 `int`。

```java
public static int bitCount(long value)
```

> 规范原文：Returns the number of one-bits in the two's complement binary representation of the specified long value. This function is sometimes referred to as the population count

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value whose bits are to be counted</dd>
</dl>

## 返回值

the number of one-bits in the two's complement binary representation of the specified long value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#bitCount}}

## 参见

- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#compare}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员