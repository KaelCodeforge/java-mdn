---
title: valueOf()
compat: java.lang.Short#valueOf
generated: true
---

# valueOf()

`Short` 的 `valueOf` 是静态方法，返回 `Short`，共 3 个重载。

```java
public static Short valueOf(String string)
public static Short valueOf(String string, int radix)
public static Short valueOf(short value)
```

> 规范原文：Returns a Short object holding the value given by the specified String. The argument is interpreted as representing a signed decimal short, exactly as if the argument were given to the #parseShort(java.lang.String) method. The result is a Short object that represents the short value specified by the string. In other words, this method returns a Short object equal to the value of: &lt;blockquote&gt…

> 其余重载：Returns a Short object holding the value extracted from the specified String when parsed with the radix given by the second argument. The first argument is interpreted as representing a signed short in the radix specified by the second argument, exactly as if the argument were given to the #parseSho…

> 其余重载：Returns a Short instance representing the specified short value. If a new Short instance is not required, this method should generally be used in preference to the constructor #Short(short), as this method is likely to yield significantly better space and time performance by caching frequently reque…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the string to be parsed</dd>
<dt><code>radix</code></dt>
<dd>the radix to be used in interpreting s</dd>
<dt><code>value</code></dt>
<dd>a short value</dd>
</dl>

## 返回值

- a Short object holding the value represented by the string argument
- a Short object holding the value represented by the string argument in the specified radix
- a Short instance representing s

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the String does not contain a parsable short | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#valueOf-String, java.lang.Short#valueOf-String-int, java.lang.Short#valueOf-short}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compare}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员