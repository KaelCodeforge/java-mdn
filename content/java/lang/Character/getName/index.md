---
title: getName()
compat: java.lang.Character#getName
generated: true
---

# getName()

`Character` 的 `getName` 是静态方法，接收 1 个参数，返回 `String`。

```java
public static String getName(int codePoint)
```

> 规范原文：Returns the Unicode name of the specified character codePoint, or null if the code point is unassigned. Note: if the specified character is not assigned a name by the UnicodeData file (part of the Unicode Character Database maintained by the Unicode Consortium), the returned name is the same as the result of expression. &lt;blockquote&gt;Character.UnicodeBlock.of(codePoint).toString().replace('_'…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>the character (Unicode code point)</dd>
</dl>

## 返回值

the Unicode name of the specified character, or null if the code point is unassigned

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#getName}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员