---
title: isHighSurrogate()
compat: java.lang.Character#isHighSurrogate
generated: true
---

# isHighSurrogate()

`Character` 的 `isHighSurrogate` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isHighSurrogate(char character)
```

> 规范原文：Determines if the given char value is a &lt;a href="http://www.unicode.org/glossary/#high_surrogate_code_unit"&gt; Unicode high-surrogate code unit&lt;/a&gt; (also known as leading-surrogate code unit). Such values do not represent characters by themselves, but are used in the representation of &lt;a href="#supplementary"&gt;supplementary characters&lt;/a&gt; in the UTF-16 encoding

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the char value to be tested</dd>
</dl>

## 返回值

true if the char value is between #MIN_HIGH_SURROGATE and #MAX_HIGH_SURROGATE inclusive; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isHighSurrogate}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员