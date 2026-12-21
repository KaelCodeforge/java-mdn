---
title: DIRECTIONALITY_NONSPACING_MARK
compat: java.lang.Character#DIRECTIONALITY_NONSPACING_MARK
---

# DIRECTIONALITY_NONSPACING_MARK

```java
public static final byte DIRECTIONALITY_NONSPACING_MARK
```

## 描述

Unicode 双向类别 `NSM`（Nonspacing Mark，非间距标记）的常量，属于弱类型（Weak）。组合重音 U+0300 等不占间距的附加标记双向类别是 `NSM`，`Character.getDirectionality(char)` 对它们返回这个值。

## 字段值

类型 `byte`，值为 `8`，表示双向类别 `NSM`。注意不要和通用类别里的 `NON_SPACING_MARK` 混淆：这是两套不同的属性，组合重音 U+0300 的通用类别是 `NON_SPACING_MARK`（值为 `6`），双向类别是 `DIRECTIONALITY_NONSPACING_MARK`（值为 `8`）。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-nonspacing-mark-basic -->
```java
char nsm = '\u0300';
System.out.println("DIRECTIONALITY_NONSPACING_MARK = " + Character.DIRECTIONALITY_NONSPACING_MARK);
// => DIRECTIONALITY_NONSPACING_MARK = 8
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) nsm)
        + Character.getDirectionality(nsm));
// => U+0300 的 getDirectionality = 8
System.out.println("getDirectionality(NSM) == DIRECTIONALITY_NONSPACING_MARK -> "
        + (Character.getDirectionality(nsm) == Character.DIRECTIONALITY_NONSPACING_MARK));
// => getDirectionality(NSM) == DIRECTIONALITY_NONSPACING_MARK -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 NSM -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_NONSPACING_MARK));
// => 'A' 的 getDirectionality = 0，是 NSM -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_NONSPACING_MARK}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#NON_SPACING_MARK}}：对应的通用类别常量
- [`Character`](../index.md)：这个类型的全部成员
