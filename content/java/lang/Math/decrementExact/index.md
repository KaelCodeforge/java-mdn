---
title: decrementExact()
compat: java.lang.Math#decrementExact
generated: true
---

# decrementExact()

`Math` 的 `decrementExact` 是静态方法，接收 1 个参数，返回 `int`，共 2 个重载。

```java
public static int decrementExact(int value)
public static long decrementExact(long value)
```

> 规范原文：Returns the argument decremented by one, throwing an exception if the result overflows an int

> 其余重载：Returns the argument decremented by one, throwing an exception if the result overflows a long

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to decrement</dd>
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

{{Compat java.lang.Math#decrementExact-int, java.lang.Math#decrementExact-long}}

## 参见

- {{Jref java.lang.Math#IEEEremainder}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Math#abs-double}} —— 同类的方法，放在一起看更清楚
- [`Math`](../index.md) —— 这个类型的全部成员