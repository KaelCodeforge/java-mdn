---
title: reverseBytes()
compat: java.lang.Long#reverseBytes
generated: true
---

# reverseBytes()

`Long` 的 `reverseBytes` 是静态方法，接收 1 个参数，返回 `long`。

```java
public static long reverseBytes(long value)
```

> 规范原文：Returns the value obtained by reversing the order of the bytes in the two's complement representation of the specified long value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value whose bytes are to be reversed</dd>
</dl>

## 返回值

the value obtained by reversing the bytes in the specified long value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#reverseBytes}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员