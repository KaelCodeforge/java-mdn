---
title: DECIMAL_DIGIT_NUMBER
compat: java.lang.Character#DECIMAL_DIGIT_NUMBER
---

# DECIMAL_DIGIT_NUMBER

```java
public static final byte DECIMAL_DIGIT_NUMBER
```

## 描述

Unicode 通用类别 `Nd`（Number, decimal digit，十进制数字）的类别常量。ASCII 数字 `0` 到 `9`，以及阿拉伯-印度数字等其他文字系统中的十进制数字都属于这一类，`Character.getType('7')` 返回这个值。

## 字段值

类型 `byte`，值为 `9`，表示通用类别 `Nd`。它和 `Character.isDigit(char)` 的判定范围一致：只有 `Nd` 类别的字符才让 `isDigit` 返回 `true`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#decimal-digit-number-basic -->
```java
char nd = '7';
System.out.println("DECIMAL_DIGIT_NUMBER = " + Character.DECIMAL_DIGIT_NUMBER);
// => DECIMAL_DIGIT_NUMBER = 9
System.out.println("'7' 的 getType = " + Character.getType(nd));
// => '7' 的 getType = 9
System.out.println("getType('7') == DECIMAL_DIGIT_NUMBER -> "
        + (Character.getType(nd) == Character.DECIMAL_DIGIT_NUMBER));
// => getType('7') == DECIMAL_DIGIT_NUMBER -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Nd -> " + (Character.getType('A') == Character.DECIMAL_DIGIT_NUMBER));
// => 'A' 的 getType = 1，是 Nd -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DECIMAL_DIGIT_NUMBER}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#isDigit}}：判断字符是否为十进制数字
- [`Character`](../index.md)：这个类型的全部成员
