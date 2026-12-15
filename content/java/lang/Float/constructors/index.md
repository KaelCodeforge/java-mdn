---
title: Float(...)
compat: java.lang.Float#constructors
generated: true
---

# Float(...)

`Float` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public Float(String str)
public Float(double value)
public Float(float value)
```

> 规范原文：Constructs a newly allocated Float object that represents the floating-point value of type float represented by the string. The string is converted to a float value as if by the valueOf method

> 其余重载：Constructs a newly allocated Float object that represents the argument converted to type float

> 其余重载：The value of the Float

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>a string to be converted to a Float</dd>
<dt><code>value</code></dt>
<dd>the value to be represented by the Float</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the string does not contain a parsable number | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#Float-String, java.lang.Float#Float-double, java.lang.Float#Float-float}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compare}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员