---
title: StringJoiner(...)
compat: java.util.StringJoiner#constructors
generated: true
---

# StringJoiner(...)

`StringJoiner` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public StringJoiner(CharSequence delimiter)
public StringJoiner(CharSequence delimiter, CharSequence prefix, CharSequence suffix)
```

> 规范原文：Constructs a StringJoiner with no characters in it, with no prefix or suffix, and a copy of the supplied delimiter. If no characters are added to the StringJoiner and methods accessing the value of it are invoked, it will not return a prefix or suffix (or properties thereof) in the result, unless setEmptyValue has first been called

> 其余重载：Constructs a StringJoiner with no characters in it using copies of the supplied prefix, delimiter and suffix. If no characters are added to the StringJoiner and methods accessing the string value of it are invoked, it will return the prefix + suffix (or properties thereof) in the result, unless setE…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>the sequence of characters to be used between each element added to the StringJoiner value</dd>
<dt><code>prefix</code></dt>
<dd>the sequence of characters to be used at the beginning</dd>
<dt><code>suffix</code></dt>
<dd>the sequence of characters to be used at the end</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if delimiter is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringJoiner#StringJoiner-CharSequence, java.util.StringJoiner#StringJoiner-CharSequence-CharSequence-CharSequence}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringJoiner#length}} —— 同类的方法，放在一起看更清楚
- [`StringJoiner`](../index.md) —— 这个类型的全部成员