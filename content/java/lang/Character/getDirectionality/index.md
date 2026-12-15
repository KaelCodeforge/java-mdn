---
title: getDirectionality()
compat: java.lang.Character#getDirectionality
generated: true
---

# getDirectionality()

`Character` 的 `getDirectionality` 是静态方法，接收 1 个参数，返回 `byte`，共 2 个重载。

```java
public static byte getDirectionality(char character)
public static byte getDirectionality(int codePoint)
```

> 规范原文：Returns the Unicode directionality property for the given character. Character directionality is used to calculate the visual ordering of text. The directionality value of undefined char values is DIRECTIONALITY_UNDEFINED. Note: This method cannot handle &lt;a href="#supplementary"&gt; supplementary characters&lt;/a&gt;. To support all Unicode characters, including supplementary characters, use th…

> 其余重载：Returns the Unicode directionality property for the given character (Unicode code point). Character directionality is used to calculate the visual ordering of text. The directionality value of undefined character is #DIRECTIONALITY_UNDEFINED

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>char for which the directionality property is requested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) for which the directionality property is requested</dd>
</dl>

## 返回值

- the directionality property of the char value
- the directionality property of the character

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#getDirectionality-char, java.lang.Character#getDirectionality-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员