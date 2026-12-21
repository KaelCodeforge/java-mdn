---
title: DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING
compat: java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING
---

# DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING

```java
public static final byte DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING
```

## 描述

Unicode 双向类别 `RLE`（Right-to-Left Embedding，从右到左嵌入）的常量，属于强类型（Strong）。格式控制字符 U+202B RIGHT-TO-LEFT EMBEDDING 的双向类别就是 `RLE`，它开启一段从右到左的嵌入文本，直到对应的 `PDF`（U+202C）结束。

## 字段值

类型 `byte`，值为 `16`，表示双向类别 `RLE`。它描述的是不可见的格式控制字符 U+202B 自身的方向类别，而不是被它包住的文本。

## 示例

<!-- doctest java/lang/Character/CharacterFieldBidiExamples.java#directionality-right-to-left-embedding-basic -->
```java
char rle = '\u202B';
System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING = "
        + Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING);
// => DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING = 16
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) rle)
        + Character.getDirectionality(rle));
// => U+202B 的 getDirectionality = 16
System.out.println("getDirectionality(RLE) == DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING -> "
        + (Character.getDirectionality(rle) == Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING));
// => getDirectionality(RLE) == DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING -> true
System.out.println("U+202A 的 getDirectionality = " + Character.getDirectionality('\u202A')
        + "，是 RLE -> "
        + (Character.getDirectionality('\u202A') == Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING));
// => U+202A 的 getDirectionality = 14，是 RLE -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_POP_DIRECTIONAL_FORMAT}}：结束嵌入或覆盖的格式控制字符 PDF
- {{Jref java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING}}：方向相反的嵌入格式控制字符 LRE
- [`Character`](../index.md)：这个类型的全部成员
