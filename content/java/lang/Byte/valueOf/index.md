---
title: valueOf()
compat: java.lang.Byte#valueOf
generated: true
---

# valueOf()

`Byte` 的 `valueOf` 是静态方法，返回 `Byte`，共 3 个重载。

```java
public static Byte valueOf(String string)
public static Byte valueOf(String string, int radix)
public static Byte valueOf(byte value)
```

> 规范原文：Returns a Byte object holding the value given by the specified String. The argument is interpreted as representing a signed decimal byte, exactly as if the argument were given to the #parseByte(java.lang.String) method. The result is a Byte object that represents the byte value specified by the string. In other words, this method returns a Byte object equal to the value of: &lt;blockquote&gt; new…

> 其余重载：Returns a Byte object holding the value extracted from the specified String when parsed with the radix given by the second argument. The first argument is interpreted as representing a signed byte in the radix specified by the second argument, exactly as if the argument were given to the #parseByte(…

> 其余重载：Returns a Byte instance representing the specified byte value. If a new Byte instance is not required, this method should generally be used in preference to the constructor #Byte(byte), as this method is likely to yield significantly better space and time performance since all byte values are cached

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the string to be parsed</dd>
<dt><code>radix</code></dt>
<dd>the radix to be used in interpreting s</dd>
<dt><code>value</code></dt>
<dd>a byte value</dd>
</dl>

## 返回值

- a Byte object holding the value represented by the string argument
- a Byte object holding the value represented by the string argument in the specified radix
- a Byte instance representing b

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the String does not contain a parsable byte | `NumberFormatException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#valueOf-String, java.lang.Byte#valueOf-String-int, java.lang.Byte#valueOf-byte}}

## 参见

- {{Jref java.lang.Byte#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Byte#compare}} —— 同类的方法，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员