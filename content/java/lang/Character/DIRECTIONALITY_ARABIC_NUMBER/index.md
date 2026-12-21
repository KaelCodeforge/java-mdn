---
title: DIRECTIONALITY_ARABIC_NUMBER
compat: java.lang.Character#DIRECTIONALITY_ARABIC_NUMBER
---

# DIRECTIONALITY_ARABIC_NUMBER

```java
public static final byte DIRECTIONALITY_ARABIC_NUMBER
```

## 描述

Unicode 双向类别 `AN`（Arabic Number，阿拉伯数字）的常量，属于弱类型（Weak）。`Character.getDirectionality(char)` 对阿拉伯-印度数字（如 U+0660）等字符返回这个值。

## 字段值

类型 `byte`，值为 `6`，表示双向类别 `AN`。双向类别是 Unicode 双向算法（用于混排从左到右与从右到左文字）的输入；它和字符的通用类别是两套属性，例如 U+0660 的通用类别是 `DECIMAL_DIGIT_NUMBER`，双向类别却是 `AN`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-arabic-number-basic -->
```java
char an = '\u0660';
System.out.println("DIRECTIONALITY_ARABIC_NUMBER = " + Character.DIRECTIONALITY_ARABIC_NUMBER);
// => DIRECTIONALITY_ARABIC_NUMBER = 6
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) an)
        + Character.getDirectionality(an));
// => U+0660 的 getDirectionality = 6
System.out.println("getDirectionality(AN) == DIRECTIONALITY_ARABIC_NUMBER -> "
        + (Character.getDirectionality(an) == Character.DIRECTIONALITY_ARABIC_NUMBER));
// => getDirectionality(AN) == DIRECTIONALITY_ARABIC_NUMBER -> true
System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
        + "，是 AN -> " + (Character.getDirectionality('0') == Character.DIRECTIONALITY_ARABIC_NUMBER));
// => '0' 的 getDirectionality = 3，是 AN -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_ARABIC_NUMBER}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER}}：欧洲数字的双向类别
- [`Character`](../index.md)：这个类型的全部成员
