---
title: isSupplementaryCodePoint()
compat: java.lang.Character#isSupplementaryCodePoint
generated: true
---

# isSupplementaryCodePoint()

`Character` 的 `isSupplementaryCodePoint` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean isSupplementaryCodePoint(int codePoint)
```

> 规范原文：Determines whether the specified character (Unicode code point) is in the &lt;a href="#supplementary"&gt;supplementary character&lt;/a&gt; range

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the specified code point is between #MIN_SUPPLEMENTARY_CODE_POINT and #MAX_CODE_POINT inclusive; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isSupplementaryCodePoint}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员