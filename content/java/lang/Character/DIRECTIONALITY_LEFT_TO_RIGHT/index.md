---
title: DIRECTIONALITY_LEFT_TO_RIGHT
compat: java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT
---

# DIRECTIONALITY_LEFT_TO_RIGHT

```java
public static final byte DIRECTIONALITY_LEFT_TO_RIGHT
```

## 描述

Unicode 双向类别 `L`（Left-to-Right，从左到右）的常量，属于强类型（Strong）。拉丁字母 `A` 等大多数从左到右书写的字符双向类别是 `L`，`Character.getDirectionality('A')` 返回这个值。

## 字段值

类型 `byte`，值为 `0`，表示双向类别 `L`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-left-to-right-basic -->
```java
char l = 'A';
System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT = " + Character.DIRECTIONALITY_LEFT_TO_RIGHT);
// => DIRECTIONALITY_LEFT_TO_RIGHT = 0
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality(l));
// => 'A' 的 getDirectionality = 0
System.out.println("getDirectionality('A') == DIRECTIONALITY_LEFT_TO_RIGHT -> "
        + (Character.getDirectionality(l) == Character.DIRECTIONALITY_LEFT_TO_RIGHT));
// => getDirectionality('A') == DIRECTIONALITY_LEFT_TO_RIGHT -> true
System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
        + "，是 L -> " + (Character.getDirectionality('0') == Character.DIRECTIONALITY_LEFT_TO_RIGHT));
// => '0' 的 getDirectionality = 3，是 L -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT}}：从右到左书写的强类型类别
- [`Character`](../index.md)：这个类型的全部成员
