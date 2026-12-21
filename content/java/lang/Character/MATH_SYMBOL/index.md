---
title: MATH_SYMBOL
compat: java.lang.Character#MATH_SYMBOL
---

# MATH_SYMBOL

```java
public static final byte MATH_SYMBOL
```

## 描述

Unicode 通用类别 `Sm`（Math Symbol，数学符号）的类别常量。加号 `+`、等号 `=`、小于号 `<` 等用于数学表达的符号属于这一类，`Character.getType('+')` 返回这个值。

## 字段值

类型 `byte`，值为 `25`，表示通用类别 `Sm`。连字符减号 `-` 的类别是 `DASH_PUNCTUATION`（Pd），星号 `*` 的类别是 `OTHER_PUNCTUATION`（Po），都不算 `Sm`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#math-symbol-basic -->
```java
char sm = '+';
System.out.println("MATH_SYMBOL = " + Character.MATH_SYMBOL);
// => MATH_SYMBOL = 25
System.out.println("'+' 的 getType = " + Character.getType(sm));
// => '+' 的 getType = 25
System.out.println("getType('+') == MATH_SYMBOL -> "
        + (Character.getType(sm) == Character.MATH_SYMBOL));
// => getType('+') == MATH_SYMBOL -> true
System.out.println("'-' 的 getType = " + Character.getType('-')
        + "，是 Sm -> " + (Character.getType('-') == Character.MATH_SYMBOL));
// => '-' 的 getType = 20，是 Sm -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MATH_SYMBOL}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#DASH_PUNCTUATION}}：连字符减号所属的标点类别 Pd
- [`Character`](../index.md)：这个类型的全部成员
