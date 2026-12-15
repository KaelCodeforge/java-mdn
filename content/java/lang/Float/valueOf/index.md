---
title: valueOf()
compat: java.lang.Float#valueOf
generated: true
---

# valueOf()

`Float` 的 `valueOf` 是静态方法，接收 1 个参数，返回 `Float`，共 2 个重载。

```java
public static Float valueOf(String string)
public static Float valueOf(float value)
```

> 规范原文：Returns a Float object holding the float value represented by the argument string s. If s is null, then a NullPointerException is thrown. Leading and trailing whitespace characters in s are ignored. Whitespace is removed as if by the String#trim method; that is, both ASCII space and control characters are removed. The rest of s should constitute a FloatValue as described by the lexical syntax rule…

> 其余重载：Returns a Float instance representing the specified float value. If a new Float instance is not required, this method should generally be used in preference to the constructor #Float(float), as this method is likely to yield significantly better space and time performance by caching frequently reque…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the string to be parsed</dd>
<dt><code>value</code></dt>
<dd>a float value</dd>
</dl>

## 返回值

- a Float object holding the value represented by the String argument
- a Float instance representing f

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string does not contain a parsable number | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#valueOf-String, java.lang.Float#valueOf-float}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compare}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员