---
title: LETTER_NUMBER
compat: java.lang.Character#LETTER_NUMBER
---

# LETTER_NUMBER

```java
public static final byte LETTER_NUMBER
```

## 描述

Unicode 通用类别 `Nl`（Letter Number，字母数字）的类别常量。用字母或类字母符号表示的数字属于这一类，例如罗马数字 U+2160（Ⅰ），`Character.getType('\u2160')` 返回这个值。

## 字段值

类型 `byte`，值为 `10`，表示通用类别 `Nl`。普通十进制数字 `1` 属于 `DECIMAL_DIGIT_NUMBER`（Nd），不在 `Nl` 里。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#letter-number-basic -->
```java
char nl = '\u2160';
System.out.println("LETTER_NUMBER = " + Character.LETTER_NUMBER);
// => LETTER_NUMBER = 10
System.out.println(String.format("U+%04X 的 getType = ", (int) nl) + Character.getType(nl));
// => U+2160 的 getType = 10
System.out.println("getType(U+2160) == LETTER_NUMBER -> "
        + (Character.getType(nl) == Character.LETTER_NUMBER));
// => getType(U+2160) == LETTER_NUMBER -> true
System.out.println("'1' 的 getType = " + Character.getType('1')
        + "，是 Nl -> " + (Character.getType('1') == Character.LETTER_NUMBER));
// => '1' 的 getType = 9，是 Nl -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#LETTER_NUMBER}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#DECIMAL_DIGIT_NUMBER}}：十进制数字类别 Nd
- [`Character`](../index.md)：这个类型的全部成员
