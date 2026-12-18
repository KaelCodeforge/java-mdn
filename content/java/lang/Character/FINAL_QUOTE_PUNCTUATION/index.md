---
title: FINAL_QUOTE_PUNCTUATION
compat: java.lang.Character#FINAL_QUOTE_PUNCTUATION
---

# FINAL_QUOTE_PUNCTUATION

```java
public static final byte FINAL_QUOTE_PUNCTUATION
```

## 描述

Unicode 通用类别 `Pf`（Final Quote Punctuation，结束引号标点）的类别常量。用于结束一段引用或文字的标点属于这一类，例如右双角引号 U+00BB 和右单引号 U+2019，`Character.getType('\u00BB')` 返回这个值。

## 字段值

类型 `byte`，值为 `30`，表示通用类别 `Pf`。它与开始引号类别 `INITIAL_QUOTE_PUNCTUATION`（Pi）相对；ASCII 双引号 `"` 属于 `OTHER_PUNCTUATION`，不在 `Pf` 里。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#final-quote-punctuation-basic -->
```java
char pf = '\u00BB';
System.out.println("FINAL_QUOTE_PUNCTUATION = " + Character.FINAL_QUOTE_PUNCTUATION);
// => FINAL_QUOTE_PUNCTUATION = 30
System.out.println(String.format("U+%04X 的 getType = ", (int) pf) + Character.getType(pf));
// => U+00BB 的 getType = 30
System.out.println("getType(U+00BB) == FINAL_QUOTE_PUNCTUATION -> "
        + (Character.getType(pf) == Character.FINAL_QUOTE_PUNCTUATION));
// => getType(U+00BB) == FINAL_QUOTE_PUNCTUATION -> true
System.out.println("'\"' 的 getType = " + Character.getType('"')
        + "，是 Pf -> " + (Character.getType('"') == Character.FINAL_QUOTE_PUNCTUATION));
// => '"' 的 getType = 24，是 Pf -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#FINAL_QUOTE_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#INITIAL_QUOTE_PUNCTUATION}}：与之相对的开始引号类别 Pi
- [`Character`](../index.md)：这个类型的全部成员
