---
title: isSurrogate()
compat: java.lang.Character#isSurrogate
generated: true
---

# isSurrogate()

`Character` 的 `isSurrogate` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isSurrogate(char character)
```

> 规范原文：Determines if the given char value is a Unicode surrogate code unit. Such values do not represent characters by themselves, but are used in the representation of &lt;a href="#supplementary"&gt;supplementary characters&lt;/a&gt; in the UTF-16 encoding. A char value is a surrogate code unit if and only if it is either a unit or a unit

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the char value to be tested</dd>
</dl>

## 返回值

true if the char value is between #MIN_SURROGATE and #MAX_SURROGATE inclusive; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isSurrogate}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员