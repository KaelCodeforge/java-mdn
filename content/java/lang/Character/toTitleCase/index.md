---
title: toTitleCase()
compat: java.lang.Character#toTitleCase
generated: true
---

# toTitleCase()

`Character` 的 `toTitleCase` 是静态方法，接收 1 个参数，共 2 个重载。

```java
public static char toTitleCase(char character)
public static int toTitleCase(int codePoint)
```

> 规范原文：Converts the character argument to titlecase using case mapping information from the UnicodeData file. If a character has no explicit titlecase mapping and is not itself a titlecase char according to UnicodeData, then the uppercase mapping is returned as an equivalent titlecase mapping. If the char argument is already a titlecase char, the same char value will be returned. Note that Character.isTi…

> 其余重载：Converts the character (Unicode code point) argument to titlecase using case mapping information from the UnicodeData file. If a character has no explicit titlecase mapping and is not itself a titlecase char according to UnicodeData, then the uppercase mapping is returned as an equivalent titlecase…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be converted</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be converted</dd>
</dl>

## 返回值

the titlecase equivalent of the character, if any; otherwise, the character itself

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#toTitleCase-char, java.lang.Character#toTitleCase-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员