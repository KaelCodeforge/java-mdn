---
title: toIntExact()
compat: java.lang.StrictMath#toIntExact
generated: true
---

# toIntExact()

`StrictMath` 的 `toIntExact` 是静态方法，接收 1 个参数，返回 `int`。

```java
public static int toIntExact(long value)
```

> 规范原文：Returns the value of the long argument; throwing an exception if the value overflows an int

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the long value</dd>
</dl>

## 返回值

the argument as an int

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument overflows an int | `ArithmeticException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#toIntExact}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员