---
title: isISOControl()
compat: java.lang.Character#isISOControl
generated: true
---

# isISOControl()

`Character` 的 `isISOControl` 是静态方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public static boolean isISOControl(char character)
public static boolean isISOControl(int codePoint)
```

> 规范原文：Determines if the specified character is an ISO control character. A character is considered to be an ISO control character if its code is in the range '\u005Cu0000' through '\u005Cu001F' or in the range '\u005Cu007F' through '\u005Cu009F'. Note: This method cannot handle &lt;a href="#supplementary"&gt; supplementary characters&lt;/a&gt;. To support all Unicode characters, including supplementary…

> 其余重载：Determines if the referenced character (Unicode code point) is an ISO control character. A character is considered to be an ISO control character if its code is in the range '\u005Cu0000' through '\u005Cu001F' or in the range '\u005Cu007F' through '\u005Cu009F'

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the character to be tested</dd>
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point) to be tested</dd>
</dl>

## 返回值

true if the character is an ISO control character; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#isISOControl-char, java.lang.Character#isISOControl-int}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员