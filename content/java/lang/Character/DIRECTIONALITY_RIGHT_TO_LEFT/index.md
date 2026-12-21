---
title: DIRECTIONALITY_RIGHT_TO_LEFT
compat: java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT
---

# DIRECTIONALITY_RIGHT_TO_LEFT

```java
public static final byte DIRECTIONALITY_RIGHT_TO_LEFT
```

## 描述

Unicode 双向类别 `R`（Right-to-Left，从右到左）的常量，属于强类型（Strong）。希伯来字母（如 U+05D0）等从右到左书写的字符双向类别是 `R`，`Character.getDirectionality(char)` 对它们返回这个值。

## 字段值

类型 `byte`，值为 `1`，表示双向类别 `R`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-right-to-left-basic -->
```java
char r = '\u05D0';
System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT = " + Character.DIRECTIONALITY_RIGHT_TO_LEFT);
// => DIRECTIONALITY_RIGHT_TO_LEFT = 1
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) r)
        + Character.getDirectionality(r));
// => U+05D0 的 getDirectionality = 1
System.out.println("getDirectionality(R) == DIRECTIONALITY_RIGHT_TO_LEFT -> "
        + (Character.getDirectionality(r) == Character.DIRECTIONALITY_RIGHT_TO_LEFT));
// => getDirectionality(R) == DIRECTIONALITY_RIGHT_TO_LEFT -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 R -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_RIGHT_TO_LEFT));
// => 'A' 的 getDirectionality = 0，是 R -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT}}：从左到右书写的强类型类别
- [`Character`](../index.md)：这个类型的全部成员
