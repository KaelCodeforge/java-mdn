---
title: isUpperCase()
compat: java.lang.Character#isUpperCase
generated: true
---

# isUpperCase()

`Character` 的 `isUpperCase` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isUpperCase(char character)
public static boolean isUpperCase(int codePoint)
```

> 规范原文：Determines if the specified character is an uppercase character. A character is uppercase if its general category type, provided by Character.getType(ch), is UPPERCASE_LETTER. or it has contributory property Other_Uppercase as defined by the Unicode Standard. The following are examples of uppercase characters: &lt;blockquote&gt;&lt;pre&gt; A B C D E F G H I J K L M N O P Q R S T U V W X Y Z ' u00C…

> 其余重载：Determines if the specified character (Unicode code point) is an uppercase character. A character is uppercase if its general category type, provided by getType(codePoint), is UPPERCASE_LETTER, or it has contributory property Other_Uppercase as defined by the Unicode Standard. The following are exam…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is uppercase; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isUpperCase-char, java.lang.Character#isUpperCase-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员