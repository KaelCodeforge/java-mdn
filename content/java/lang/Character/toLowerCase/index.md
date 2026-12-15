---
title: toLowerCase()
compat: java.lang.Character#toLowerCase
generated: true
---

# toLowerCase()

`Character` 的 `toLowerCase` 是静态方法，接收 1 个参数，共 2 个重载。

```java
public static char toLowerCase(char character)
public static int toLowerCase(int codePoint)
```

> 规范原文：Converts the character argument to lowercase using case mapping information from the UnicodeData file. Note that Character.isLowerCase(Character.toLowerCase(ch)) does not always return true for some ranges of characters, particularly those that are symbols or ideographs. In general, String#toLowerCase() should be used to map characters to lowercase. String case mapping methods have several benefit…

> 其余重载：Converts the character (Unicode code point) argument to lowercase using case mapping information from the UnicodeData file. Note that Character.isLowerCase(Character.toLowerCase(codePoint)) does not always return true for some ranges of characters, particularly those that are symbols or ideographs.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be converted</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be converted</dd>
</dl>

## 返回值

- the lowercase equivalent of the character, if any; otherwise, the character itself
- the lowercase equivalent of the character (Unicode code point), if any; otherwise, the character itself

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#toLowerCase-char, java.lang.Character#toLowerCase-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员