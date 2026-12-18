---
title: DIRECTIONALITY_SEGMENT_SEPARATOR
compat: java.lang.Character#DIRECTIONALITY_SEGMENT_SEPARATOR
---

# DIRECTIONALITY_SEGMENT_SEPARATOR

```java
public static final byte DIRECTIONALITY_SEGMENT_SEPARATOR
```

## 描述

Unicode 双向类别 `S`（Segment Separator，段分隔符）的常量，属于中性类型（Neutral）。制表符 U+0009 TAB 的双向类别就是 `S`，`Character.getDirectionality('\t')` 返回这个值。

## 字段值

类型 `byte`，值为 `11`，表示双向类别 `S`。普通空格 U+0020 的双向类别是 `DIRECTIONALITY_WHITESPACE`，不要和 `S` 混淆。

## 示例

<!-- doctest java/lang/Character/CharacterFieldBidiExamples.java#directionality-segment-separator-basic -->
```java
char s = '\t';
System.out.println("DIRECTIONALITY_SEGMENT_SEPARATOR = "
        + Character.DIRECTIONALITY_SEGMENT_SEPARATOR);
// => DIRECTIONALITY_SEGMENT_SEPARATOR = 11
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) s)
        + Character.getDirectionality(s));
// => U+0009 的 getDirectionality = 11
System.out.println("getDirectionality('\\t') == DIRECTIONALITY_SEGMENT_SEPARATOR -> "
        + (Character.getDirectionality(s) == Character.DIRECTIONALITY_SEGMENT_SEPARATOR));
// => getDirectionality('\t') == DIRECTIONALITY_SEGMENT_SEPARATOR -> true
System.out.println("' ' 的 getDirectionality = " + Character.getDirectionality(' ')
        + "，是 S -> "
        + (Character.getDirectionality(' ') == Character.DIRECTIONALITY_SEGMENT_SEPARATOR));
// => ' ' 的 getDirectionality = 12，是 S -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_SEGMENT_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_WHITESPACE}}：空格所属的空白方向类别 WS
- [`Character`](../index.md)：这个类型的全部成员
