---
title: forDigit()
compat: java.lang.Character#forDigit
generated: true
---

# forDigit()

`Character` 的 `forDigit` 是静态方法，接收 2 个参数，返回 `char`。

```java
public static char forDigit(int digit, int radix)
```

> 规范原文：Determines the character representation for a specific digit in the specified radix. If the value of radix is not a valid radix, or the value of digit is not a valid digit in the specified radix, the null character ('\u005Cu0000') is returned. The radix argument is valid if it is greater than or equal to MIN_RADIX and less than or equal to MAX_RADIX. The digit argument is valid if 0 &lt;= digit &l…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>digit</code></dt>
<dd>the number to convert to a character</dd>
<dt><code>radix</code></dt>
<dd>the radix</dd>
</dl>

## 返回值

the char representation of the specified digit in the specified radix

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#forDigit}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员