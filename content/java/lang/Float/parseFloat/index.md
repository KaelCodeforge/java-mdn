---
title: parseFloat()
compat: java.lang.Float#parseFloat
generated: true
---

# parseFloat()

`Float` 的 `parseFloat` 是静态方法，接收 1 个参数，返回 `float`。

```java
public static float parseFloat(String string)
```

> 规范原文：Returns a new float initialized to the value represented by the specified String, as performed by the valueOf method of class Float

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the string to be parsed</dd>
</dl>

## 返回值

the float value represented by the string argument

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string is null | `NullPointerException` |
| if the string does not contain a parsable float | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#parseFloat}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compare}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员