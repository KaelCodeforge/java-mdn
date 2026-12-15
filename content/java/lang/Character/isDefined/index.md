---
title: isDefined()
compat: java.lang.Character#isDefined
generated: true
---

# isDefined()

`Character` 的 `isDefined` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isDefined(char character)
public static boolean isDefined(int codePoint)
```

> 规范原文：Determines if a character is defined in Unicode. A character is defined if at least one of the following is true: &lt;ul&gt; &lt;li&gt;It has an entry in the UnicodeData file. &lt;li&gt;It has a value in a range defined by the UnicodeData file. &lt;/ul&gt; Note: This method cannot handle &lt;a href="#supplementary"&gt; supplementary characters&lt;/a&gt;. To support all Unicode characters, includin…

> 其余重载：Determines if a character (Unicode code point) is defined in Unicode. A character is defined if at least one of the following is true: &lt;ul&gt; &lt;li&gt;It has an entry in the UnicodeData file. &lt;li&gt;It has a value in a range defined by the UnicodeData file. &lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character has a defined meaning in Unicode; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isDefined-char, java.lang.Character#isDefined-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员