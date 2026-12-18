---
title: DIRECTIONALITY_PARAGRAPH_SEPARATOR
compat: java.lang.Character#DIRECTIONALITY_PARAGRAPH_SEPARATOR
---

# DIRECTIONALITY_PARAGRAPH_SEPARATOR

```java
public static final byte DIRECTIONALITY_PARAGRAPH_SEPARATOR
```

## 描述

Unicode 双向类别 `B`（Paragraph Separator，段落分隔符）的常量，属于中性类型（Neutral）。换行符 `\n`（U+000A）等段落分隔字符双向类别是 `B`，`Character.getDirectionality('\n')` 返回这个值。

## 字段值

类型 `byte`，值为 `10`，表示双向类别 `B`。双向算法在每个段落分隔符处重新开始段落级的方向计算。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-paragraph-separator-basic -->
```java
char b = '\n';
System.out.println("DIRECTIONALITY_PARAGRAPH_SEPARATOR = "
        + Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR);
// => DIRECTIONALITY_PARAGRAPH_SEPARATOR = 10
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) b)
        + Character.getDirectionality(b));
// => U+000A 的 getDirectionality = 10
System.out.println("getDirectionality('\\n') == DIRECTIONALITY_PARAGRAPH_SEPARATOR -> "
        + (Character.getDirectionality(b) == Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR));
// => getDirectionality('\n') == DIRECTIONALITY_PARAGRAPH_SEPARATOR -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 B -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR));
// => 'A' 的 getDirectionality = 0，是 B -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_PARAGRAPH_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_SEGMENT_SEPARATOR}}：另一类中性类型：段分隔符
- [`Character`](../index.md)：这个类型的全部成员
