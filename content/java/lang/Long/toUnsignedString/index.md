---
title: toUnsignedString()
compat: java.lang.Long#toUnsignedString
generated: true
---

# toUnsignedString()

`Long` 的 `toUnsignedString` 是静态方法，接收 1 个参数，返回 `String`，共 2 个重载。

```java
public static String toUnsignedString(long value)
public static String toUnsignedString(long value, int radix)
```

> 规范原文：Returns a string representation of the argument as an unsigned decimal value. The argument is converted to unsigned decimal representation and returned as a string exactly as if the argument and radix 10 were given as arguments to the #toUnsignedString(long, int) method

> 其余重载：Returns a string representation of the first argument as an unsigned integer value in the radix specified by the second argument. If the radix is smaller than Character.MIN_RADIX or larger than Character.MAX_RADIX, then the radix 10 is used instead. Note that since the first argument is treated as a…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>an integer to be converted to an unsigned string</dd>
<dt><code>radix</code></dt>
<dd>the radix to use in the string representation</dd>
</dl>

## 返回值

- an unsigned string representation of the argument
- an unsigned string representation of the argument in the specified radix

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#toUnsignedString-long, java.lang.Long#toUnsignedString-long-int}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员