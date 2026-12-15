---
title: highSurrogate()
compat: java.lang.Character#highSurrogate
generated: true
---

# highSurrogate()

`Character` 的 `highSurrogate` 是静态方法，接收 1 个参数，返回 `char`。

```java
public static char highSurrogate(int codePoint)
```

> 规范原文：Returns the leading surrogate (a &lt;a href="http://www.unicode.org/glossary/#high_surrogate_code_unit"&gt; high surrogate code unit&lt;/a&gt;) of the &lt;a href="http://www.unicode.org/glossary/#surrogate_pair"&gt; surrogate pair&lt;/a&gt; representing the specified supplementary character (Unicode code point) in the UTF-16 encoding. If the specified character is not a &lt;a href="Character.html#…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>a supplementary character (Unicode code point)</dd>
</dl>

## 返回值

the leading surrogate code unit used to represent the character in the UTF-16 encoding

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#highSurrogate}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员