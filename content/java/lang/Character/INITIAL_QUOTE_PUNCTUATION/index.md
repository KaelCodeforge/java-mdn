---
title: INITIAL_QUOTE_PUNCTUATION
compat: java.lang.Character#INITIAL_QUOTE_PUNCTUATION
---

# INITIAL_QUOTE_PUNCTUATION

```java
public static final byte INITIAL_QUOTE_PUNCTUATION
```

## 描述

Unicode 通用类别 `Pi`（Initial Quote Punctuation，开始引号标点）的类别常量。用于开始一段引用或文字的标点属于这一类，例如左双角引号 U+00AB 和左单引号 U+2018，`Character.getType('\u00AB')` 返回这个值。

## 字段值

类型 `byte`，值为 `29`，表示通用类别 `Pi`。它与结束引号类别 `FINAL_QUOTE_PUNCTUATION`（Pf）相对；ASCII 单引号 `'` 属于 `OTHER_PUNCTUATION`，不在 `Pi` 里。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#initial-quote-punctuation-basic -->
```java
char pi = '\u00AB';
System.out.println("INITIAL_QUOTE_PUNCTUATION = " + Character.INITIAL_QUOTE_PUNCTUATION);
// => INITIAL_QUOTE_PUNCTUATION = 29
System.out.println(String.format("U+%04X 的 getType = ", (int) pi) + Character.getType(pi));
// => U+00AB 的 getType = 29
System.out.println("getType(U+00AB) == INITIAL_QUOTE_PUNCTUATION -> "
        + (Character.getType(pi) == Character.INITIAL_QUOTE_PUNCTUATION));
// => getType(U+00AB) == INITIAL_QUOTE_PUNCTUATION -> true
System.out.println("U+00BB 的 getType = " + Character.getType('\u00BB')
        + "，是 Pi -> " + (Character.getType('\u00BB') == Character.INITIAL_QUOTE_PUNCTUATION));
// => U+00BB 的 getType = 30，是 Pi -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#INITIAL_QUOTE_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#FINAL_QUOTE_PUNCTUATION}}：与之相对的结束引号类别 Pf
- [`Character`](../index.md)：这个类型的全部成员
