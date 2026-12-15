---
title: Byte(...)
compat: java.lang.Byte#constructors
generated: true
---

# Byte(...)

`Byte` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public Byte(String str)
public Byte(byte value)
```

> 规范原文：Constructs a newly allocated Byte object that represents the byte value indicated by the String parameter. The string is converted to a byte value in exactly the manner used by the parseByte method for radix 10

> 其余重载：The value of the Byte

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the String to be converted to a Byte</dd>
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the String does not contain a parsable byte | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#Byte-String, java.lang.Byte#Byte-byte}}

## 参见

- {{Jref java.lang.Byte#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Byte#compare}} —— 同类的方法，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员