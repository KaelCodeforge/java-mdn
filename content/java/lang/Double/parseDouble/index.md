---
title: parseDouble()
compat: java.lang.Double#parseDouble
generated: true
---

# parseDouble()

`Double` 的 `parseDouble` 是静态方法，接收 1 个参数，返回 `double`。

```java
public static double parseDouble(String string)
```

> 规范原文：Returns a new double initialized to the value represented by the specified String, as performed by the valueOf method of class Double

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the string to be parsed</dd>
</dl>

## 返回值

the double value represented by the string argument

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string is null | `NullPointerException` |
| if the string does not contain a parsable double | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#parseDouble}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员