---
title: isMirrored()
compat: java.lang.Character#isMirrored
generated: true
---

# isMirrored()

`Character` 的 `isMirrored` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isMirrored(char character)
public static boolean isMirrored(int codePoint)
```

> 规范原文：Determines whether the character is mirrored according to the Unicode specification. Mirrored characters should have their glyphs horizontally mirrored when displayed in text that is right-to-left. For example, '\u005Cu0028' LEFT PARENTHESIS is semantically defined to be an opening parenthesis. This will appear as a "(" in text that is left-to-right but as a ")" in text that is right-to-left. Note…

> 其余重载：Determines whether the specified character (Unicode code point) is mirrored according to the Unicode specification. Mirrored characters should have their glyphs horizontally mirrored when displayed in text that is right-to-left. For example, '\u005Cu0028' LEFT PARENTHESIS is semantically defined to…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>char for which the mirrored property is requested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

- true if the char is mirrored, false if the char is not mirrored or is not defined
- true if the character is mirrored, false if the character is not mirrored or is not defined

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isMirrored-char, java.lang.Character#isMirrored-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员