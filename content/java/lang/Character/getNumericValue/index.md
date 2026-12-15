---
title: getNumericValue()
compat: java.lang.Character#getNumericValue
generated: true
---

# getNumericValue()

`Character` 的 `getNumericValue` 是静态方法，接收 1 个参数，返回 `int`，共 2 个重载。

```java
public static int getNumericValue(char character)
public static int getNumericValue(int codePoint)
```

> 规范原文：Returns the int value that the specified Unicode character represents. For example, the character '\u005Cu216C' (the roman numeral fifty) will return an int with a value of 50. The letters A-Z in their uppercase ('\u005Cu0041' through '\u005Cu005A'), lowercase ('\u005Cu0061' through '\u005Cu007A'), and full width variant ('\u005CuFF21' through '\u005CuFF3A' and '\u005CuFF41' through '\u005CuFF5A')…

> 其余重载：Returns the int value that the specified character (Unicode code point) represents. For example, the character '\u005Cu216C' (the Roman numeral fifty) will return an int with a value of 50. The letters A-Z in their uppercase ('\u005Cu0041' through '\u005Cu005A'), lowercase ('\u005Cu0061' through '\u…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be converted</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be converted</dd>
</dl>

## 返回值

the numeric value of the character, as a nonnegative int value; -2 if the character has a numeric value that is not a nonnegative integer; -1 if the character has no numeric value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#getNumericValue-char, java.lang.Character#getNumericValue-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员