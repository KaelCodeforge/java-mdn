---
title: valueOf()
compat: java.lang.Long#valueOf
generated: true
---

# valueOf()

`Long` 的 `valueOf` 是静态方法，返回 `Long`，共 3 个重载。

```java
public static Long valueOf(String string)
public static Long valueOf(String string, int radix)
public static Long valueOf(long value)
```

> 规范原文：Returns a Long object holding the value of the specified String. The argument is interpreted as representing a signed decimal long, exactly as if the argument were given to the #parseLong(java.lang.String) method. The result is a Long object that represents the integer value specified by the string. In other words, this method returns a Long object equal to the value of: &lt;blockquote&gt; new Lon…

> 其余重载：Returns a Long object holding the value extracted from the specified String when parsed with the radix given by the second argument. The first argument is interpreted as representing a signed long in the radix specified by the second argument, exactly as if the arguments were given to the int) metho…

> 其余重载：Returns a Long instance representing the specified long value. If a new Long instance is not required, this method should generally be used in preference to the constructor #Long(long), as this method is likely to yield significantly better space and time performance by caching frequently requested…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the string to be parsed</dd>
<dt><code>radix</code></dt>
<dd>the radix to be used in interpreting s</dd>
<dt><code>value</code></dt>
<dd>a long value</dd>
</dl>

## 返回值

- a Long object holding the value represented by the string argument
- a Long object holding the value represented by the string argument in the specified radix
- a Long instance representing l

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the string cannot be parsed as a long | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#valueOf-String, java.lang.Long#valueOf-String-int, java.lang.Long#valueOf-long}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员