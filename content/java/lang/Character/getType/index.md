---
title: getType()
compat: java.lang.Character#getType
generated: true
---

# getType()

`Character` 的 `getType` 是静态方法，接收 1 个参数，返回 `int`，共 2 个重载。

```java
public static int getType(char character)
public static int getType(int codePoint)
```

> 规范原文：Returns a value indicating a character's general category. Note: This method cannot handle &lt;a href="#supplementary"&gt; supplementary characters&lt;/a&gt;. To support all Unicode characters, including supplementary characters, use the #getType(int) method

> 其余重载：Returns a value indicating a character's general category

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

a value of type int representing the character's general category

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#getType-char, java.lang.Character#getType-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员