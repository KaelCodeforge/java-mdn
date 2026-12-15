---
title: toOctalString()
compat: java.lang.Long#toOctalString
generated: true
---

# toOctalString()

`Long` 的 `toOctalString` 是静态方法，接收 1 个参数，返回 `String`。

```java
public static String toOctalString(long value)
```

> 规范原文：Returns a string representation of the long argument as an unsigned integer in base 8. The unsigned long value is the argument plus 2&lt;sup&gt;64&lt;/sup&gt; if the argument is negative; otherwise, it is equal to the argument. This value is converted to a string of ASCII digits in octal (base 8) with no extra leading 0s. The value of the argument can be recovered from the returned string s by cal…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a long to be converted to a string</dd>
</dl>

## 返回值

the string representation of the unsigned long value represented by the argument in octal (base 8)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#toOctalString}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员