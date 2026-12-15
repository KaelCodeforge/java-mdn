---
title: isTitleCase()
compat: java.lang.Character#isTitleCase
generated: true
---

# isTitleCase()

`Character` 的 `isTitleCase` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isTitleCase(char character)
public static boolean isTitleCase(int codePoint)
```

> 规范原文：Determines if the specified character is a titlecase character. A character is a titlecase character if its general category type, provided by Character.getType(ch), is TITLECASE_LETTER. Some characters look like pairs of Latin letters. For example, there is an uppercase letter that looks like "LJ" and has a corresponding lowercase letter that looks like "lj". A third form, which looks like "Lj"…

> 其余重载：Determines if the specified character (Unicode code point) is a titlecase character. A character is a titlecase character if its general category type, provided by getType(codePoint), is TITLECASE_LETTER. Some characters look like pairs of Latin letters. For example, there is an uppercase letter tha…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is titlecase; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isTitleCase-char, java.lang.Character#isTitleCase-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员