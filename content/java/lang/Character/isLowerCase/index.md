---
title: isLowerCase()
compat: java.lang.Character#isLowerCase
generated: true
---

# isLowerCase()

`Character` 的 `isLowerCase` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isLowerCase(char character)
public static boolean isLowerCase(int codePoint)
```

> 规范原文：Determines if the specified character is a lowercase character. A character is lowercase if its general category type, provided by Character.getType(ch), is LOWERCASE_LETTER, or it has contributory property Other_Lowercase as defined by the Unicode Standard. The following are examples of lowercase characters: &lt;blockquote&gt;&lt;pre&gt; a b c d e f g h i j k l m n o p q r s t u v w x y z ' u00DF…

> 其余重载：Determines if the specified character (Unicode code point) is a lowercase character. A character is lowercase if its general category type, provided by getType(codePoint), is LOWERCASE_LETTER, or it has contributory property Other_Lowercase as defined by the Unicode Standard. The following are examp…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is lowercase; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isLowerCase-char, java.lang.Character#isLowerCase-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员