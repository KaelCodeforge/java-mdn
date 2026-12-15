---
title: remainderUnsigned()
compat: java.lang.Long#remainderUnsigned
generated: true
---

# remainderUnsigned()

`Long` 的 `remainderUnsigned` 是静态方法，接收 2 个参数，返回 `long`。

```java
public static long remainderUnsigned(long dividend, long divisor)
```

> 规范原文：Returns the unsigned remainder from dividing the first argument by the second where each argument and the result is interpreted as an unsigned value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>the value to be divided</dd>
<dt><code>divisor</code></dt>
<dd>the value doing the dividing</dd>
</dl>

## 返回值

the unsigned remainder of the first argument divided by the second argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#remainderUnsigned}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员