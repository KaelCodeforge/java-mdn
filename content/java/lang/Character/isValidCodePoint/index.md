---
title: isValidCodePoint()
compat: java.lang.Character#isValidCodePoint
generated: true
---

# isValidCodePoint()

`Character` 的 `isValidCodePoint` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isValidCodePoint(int codePoint)
```

> 规范原文：Determines whether the specified code point is a valid &lt;a href="http://www.unicode.org/glossary/#code_point"&gt; Unicode code point value&lt;/a&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>the Unicode code point to be tested</dd>
</dl>

## 返回值

true if the specified code point value is between #MIN_CODE_POINT and #MAX_CODE_POINT inclusive; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isValidCodePoint}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员