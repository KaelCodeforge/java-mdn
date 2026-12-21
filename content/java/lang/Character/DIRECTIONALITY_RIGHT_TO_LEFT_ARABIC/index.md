---
title: DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC
compat: java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC
---

# DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC

```java
public static final byte DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC
```

## 描述

Unicode 双向类别 `AL`（Arabic Letter，阿拉伯字母）的常量，属于强类型（Strong）。阿拉伯字母等字符按从右到左的阿拉伯书写方向排列，`Character.getDirectionality('\u0627')` 返回这个值。它与 `DIRECTIONALITY_RIGHT_TO_LEFT`（类别 `R`）同属从右到左的强类型，但 `AL` 专用于阿拉伯文等字符，在双向算法中处理数字的规则与 `R` 不同。

## 字段值

类型 `byte`，值为 `2`，表示双向类别 `AL`。判断字符是否属于该类时，把 `Character.getDirectionality(ch)` 的返回值与它比较。

## 示例

<!-- doctest java/lang/Character/CharacterFieldBidiExamples.java#directionality-right-to-left-arabic-basic -->
```java
char al = '\u0627';
System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC = "
        + Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC);
// => DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC = 2
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) al)
        + Character.getDirectionality(al));
// => U+0627 的 getDirectionality = 2
System.out.println("getDirectionality(AL) == DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC -> "
        + (Character.getDirectionality(al) == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC));
// => getDirectionality(AL) == DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 AL -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC));
// => 'A' 的 getDirectionality = 0，是 AL -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT}}：另一类从右到左的强方向类别
- [`Character`](../index.md)：这个类型的全部成员
