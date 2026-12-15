---
title: toHexString()
compat: java.lang.Double#toHexString
generated: true
---

# toHexString()

`Double` 的 `toHexString` 是静态方法，接收 1 个参数，返回 `String`。

```java
public static String toHexString(double value)
```

> 规范原文：Returns a hexadecimal string representation of the double argument. All characters mentioned below are ASCII characters. &lt;ul&gt; &lt;li&gt;If the argument is NaN, the result is the string "NaN". &lt;li&gt;Otherwise, the result is a string that represents the sign and magnitude of the argument. If the sign is negative, the first character of the result is '-' ('\u005Cu002D'); if the sign is posi…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the double to be converted</dd>
</dl>

## 返回值

a hex string representation of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#toHexString}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员