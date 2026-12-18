---
title: DIRECTIONALITY_POP_DIRECTIONAL_FORMAT
compat: java.lang.Character#DIRECTIONALITY_POP_DIRECTIONAL_FORMAT
---

# DIRECTIONALITY_POP_DIRECTIONAL_FORMAT

```java
public static final byte DIRECTIONALITY_POP_DIRECTIONAL_FORMAT
```

## 描述

Unicode 双向类别 `PDF`（Pop Directional Format，弹出方向格式）的常量，属于弱类型（Weak）。格式化字符 U+202C 的双向类别是 `PDF`，`Character.getDirectionality('\u202C')` 返回这个值。

## 字段值

类型 `byte`，值为 `18`，表示双向类别 `PDF`。它与 `LRE`、`RLE`、`LRO`、`RLO` 等嵌入或覆盖控制字符配对，用于结束最近一次开启的方向控制。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-pop-directional-format-basic -->
```java
char pdf = '\u202C';
System.out.println("DIRECTIONALITY_POP_DIRECTIONAL_FORMAT = "
        + Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT);
// => DIRECTIONALITY_POP_DIRECTIONAL_FORMAT = 18
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) pdf)
        + Character.getDirectionality(pdf));
// => U+202C 的 getDirectionality = 18
System.out.println("getDirectionality(PDF) == DIRECTIONALITY_POP_DIRECTIONAL_FORMAT -> "
        + (Character.getDirectionality(pdf) == Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT));
// => getDirectionality(PDF) == DIRECTIONALITY_POP_DIRECTIONAL_FORMAT -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 PDF -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT));
// => 'A' 的 getDirectionality = 0，是 PDF -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_POP_DIRECTIONAL_FORMAT}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING}}：开启从左到右嵌入的控制字符
- [`Character`](../index.md)：这个类型的全部成员
