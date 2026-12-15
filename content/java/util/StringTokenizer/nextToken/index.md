---
title: nextToken()
compat: java.util.StringTokenizer#nextToken
generated: true
---

# nextToken()

`StringTokenizer` 的 `nextToken` 是实例方法，返回 `String`，共 2 个重载。

```java
public String nextToken()
public String nextToken(String delimiter)
```

> 规范原文：Returns the next token from this string tokenizer

> 其余重载：Returns the next token in this string tokenizer's string. First, the set of characters considered to be delimiters by this StringTokenizer object is changed to be the characters in the string delim. Then the next token in the string after the current position is returned. The current position is adv…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>the new delimiters</dd>
</dl>

## 返回值

- the next token from this string tokenizer
- the next token, after switching to the new delimiter set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringTokenizer#nextToken, java.util.StringTokenizer#nextToken-String}}

## 参见

- {{Jref java.util.StringTokenizer#countTokens}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 同类的方法，放在一起看更清楚
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员