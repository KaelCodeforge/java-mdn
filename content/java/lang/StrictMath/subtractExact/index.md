---
title: subtractExact()
compat: java.lang.StrictMath#subtractExact
generated: true
---

# subtractExact()

`StrictMath` 的 `subtractExact` 是静态方法，接收 2 个参数，共 2 个重载。

```java
public static int subtractExact(int value, int other)
public static long subtractExact(long value, long other)
```

> 规范原文：Returns the difference of the arguments, throwing an exception if the result overflows an int

> 其余重载：Returns the difference of the arguments, throwing an exception if the result overflows a long

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the first value</dd>
<dt><code>other</code></dt>
<dd>the second value to subtract from the first</dd>
</dl>

## 返回值

the result

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the result overflows an int | `ArithmeticException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StrictMath#subtractExact-int-int, java.lang.StrictMath#subtractExact-long-long}}

## 参见

- {{Jref java.lang.StrictMath#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StrictMath#abs-double}} —— 同类的方法，放在一起看更清楚
- [`StrictMath`](../index.md) —— 这个类型的全部成员