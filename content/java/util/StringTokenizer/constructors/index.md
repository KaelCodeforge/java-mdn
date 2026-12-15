---
title: StringTokenizer(...)
compat: java.util.StringTokenizer#constructors
generated: true
---

# StringTokenizer(...)

`StringTokenizer` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public StringTokenizer(String str)
public StringTokenizer(String str, String delim)
public StringTokenizer(String str, String delim, boolean returnDelims)
```

> 规范原文：Constructs a string tokenizer for the specified string. The tokenizer uses the default delimiter set, which is " t n r f": the space character, the tab character, the newline character, the carriage-return character, and the form-feed character. Delimiter characters themselves will not be treated as tokens

> 其余重载：Constructs a string tokenizer for the specified string. The characters in the delim argument are the delimiters for separating tokens. Delimiter characters themselves will not be treated as tokens. Note that if delim is null, this constructor does not throw an exception. However, trying to invoke ot…

> 其余重载：Constructs a string tokenizer for the specified string. All characters in the delim argument are the delimiters for separating tokens. If the returnDelims flag is true, then the delimiter characters are also returned as tokens. Each delimiter is returned as a string of length one. If the flag is fal…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>a string to be parsed</dd>
<dt><code>delim</code></dt>
<dd>the delimiters</dd>
<dt><code>returnDelims</code></dt>
<dd>flag indicating whether to return the delimiters as tokens</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringTokenizer#StringTokenizer-String, java.util.StringTokenizer#StringTokenizer-String-String, java.util.StringTokenizer#StringTokenizer-String-String-boolean}}

## 参见

- {{Jref java.util.StringTokenizer#countTokens}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 同类的方法，放在一起看更清楚
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员