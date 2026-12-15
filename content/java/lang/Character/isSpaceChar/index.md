---
title: isSpaceChar()
compat: java.lang.Character#isSpaceChar
generated: true
---

# isSpaceChar()

`Character` 的 `isSpaceChar` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isSpaceChar(char character)
public static boolean isSpaceChar(int codePoint)
```

> 规范原文：Determines if the specified character is a Unicode space character. A character is considered to be a space character if and only if it is specified to be a space character by the Unicode Standard. This method returns true if the character's general category type is any of the following: &lt;ul&gt; &lt;li&gt; SPACE_SEPARATOR &lt;li&gt; LINE_SEPARATOR &lt;li&gt; PARAGRAPH_SEPARATOR &lt;/ul&gt; Note…

> 其余重载：Determines if the specified character (Unicode code point) is a Unicode space character. A character is considered to be a space character if and only if it is specified to be a space character by the Unicode Standard. This method returns true if the character's general category type is any of the f…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is a space character; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isSpaceChar-char, java.lang.Character#isSpaceChar-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员