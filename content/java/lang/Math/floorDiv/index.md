---
title: floorDiv()
compat: java.lang.Math#floorDiv
generated: true
---

# floorDiv()

`Math` 的 `floorDiv` 是静态方法，接收 2 个参数，共 2 个重载。

```java
public static int floorDiv(int dividend, int divisor)
public static long floorDiv(long dividend, long divisor)
```

> 规范原文：Returns the largest (closest to positive infinity) int value that is less than or equal to the algebraic quotient. There is one special case, if the dividend is the Integer.MIN_VALUE and the divisor is -1, then integer overflow occurs and the result is equal to the Integer.MIN_VALUE. Normal integer division operates under the round to zero rounding mode (truncation). This operation instead acts un…

> 其余重载：Returns the largest (closest to positive infinity) long value that is less than or equal to the algebraic quotient. There is one special case, if the dividend is the Long.MIN_VALUE and the divisor is -1, then integer overflow occurs and the result is equal to the Long.MIN_VALUE. Normal integer divis…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>the dividend</dd>
<dt><code>divisor</code></dt>
<dd>the divisor</dd>
</dl>

## 返回值

- the largest (closest to positive infinity) int value that is less than or equal to the algebraic quotient
- the largest (closest to positive infinity) long value that is less than or equal to the algebraic quotient

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the divisor y is zero | `ArithmeticException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Math#floorDiv-int-int, java.lang.Math#floorDiv-long-long}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员