---
title: DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING
compat: java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING
---

# DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING

```java
public static final byte DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING
```

## 描述

Unicode 双向类别 `LRE`（Left-to-Right Embedding，从左到右嵌入）的常量，属于强类型（Strong）。格式化字符 U+202A 的双向类别是 `LRE`，`Character.getDirectionality('\u202A')` 返回这个值。

## 字段值

类型 `byte`，值为 `14`，表示双向类别 `LRE`。它是双向算法的格式控制字符，用来在文本中临时嵌入一段从左到右的文本，效果一直持续到对应的 `PDF`（U+202C）为止。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-left-to-right-embedding-basic -->
```java
char lre = '\u202A';
System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING = "
        + Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING);
// => DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING = 14
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) lre)
        + Character.getDirectionality(lre));
// => U+202A 的 getDirectionality = 14
System.out.println("getDirectionality(LRE) == DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING -> "
        + (Character.getDirectionality(lre) == Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING));
// => getDirectionality(LRE) == DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 LRE -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING));
// => 'A' 的 getDirectionality = 0，是 LRE -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_POP_DIRECTIONAL_FORMAT}}：结束嵌入的格式控制字符
- [`Character`](../index.md)：这个类型的全部成员
