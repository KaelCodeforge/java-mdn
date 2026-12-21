---
title: DIRECTIONALITY_WHITESPACE
compat: java.lang.Character#DIRECTIONALITY_WHITESPACE
---

# DIRECTIONALITY_WHITESPACE

```java
public static final byte DIRECTIONALITY_WHITESPACE
```

## 描述

Unicode 双向类别 `WS`（Whitespace，空白）的常量，属于中性类型（Neutral）。空格 U+0020 的双向类别就是 `WS`，`Character.getDirectionality(' ')` 返回这个值。

## 字段值

类型 `byte`，值为 `12`，表示双向类别 `WS`。不是所有空白字符都是 `WS`：制表符 U+0009 属于 `DIRECTIONALITY_SEGMENT_SEPARATOR`，不换行空格 U+00A0 属于 `DIRECTIONALITY_COMMON_NUMBER_SEPARATOR`，换行符 U+000A 属于 `DIRECTIONALITY_PARAGRAPH_SEPARATOR`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldBidiExamples.java#directionality-whitespace-basic -->
```java
char ws = ' ';
System.out.println("DIRECTIONALITY_WHITESPACE = " + Character.DIRECTIONALITY_WHITESPACE);
// => DIRECTIONALITY_WHITESPACE = 12
System.out.println("' ' 的 getDirectionality = " + Character.getDirectionality(ws));
// => ' ' 的 getDirectionality = 12
System.out.println("getDirectionality(' ') == DIRECTIONALITY_WHITESPACE -> "
        + (Character.getDirectionality(ws) == Character.DIRECTIONALITY_WHITESPACE));
// => getDirectionality(' ') == DIRECTIONALITY_WHITESPACE -> true
System.out.println("'\\u00A0' 的 getDirectionality = " + Character.getDirectionality('\u00A0')
        + "，是 WS -> "
        + (Character.getDirectionality('\u00A0') == Character.DIRECTIONALITY_WHITESPACE));
// => '\u00A0' 的 getDirectionality = 7，是 WS -> false
System.out.println("'\\t' 的 getDirectionality = " + Character.getDirectionality('\t')
        + "，是 WS -> "
        + (Character.getDirectionality('\t') == Character.DIRECTIONALITY_WHITESPACE));
// => '\t' 的 getDirectionality = 11，是 WS -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_WHITESPACE}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_SEGMENT_SEPARATOR}}：制表符所属的段分隔符方向类别 S
- [`Character`](../index.md)：这个类型的全部成员
