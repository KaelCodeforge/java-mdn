---
title: COMBINING_SPACING_MARK
compat: java.lang.Character#COMBINING_SPACING_MARK
---

# COMBINING_SPACING_MARK

```java
public static final byte COMBINING_SPACING_MARK
```

## 描述

Unicode 通用类别 `Mc`（Mark, spacing combining，组合用间距标记）的类别常量。这类字符本身占据间距，例如天城文的元音符号 U+0903。`Character.getType(char)` 对属于该类别的字符会返回这个值。

## 字段值

类型 `byte`，值为 `8`，表示通用类别 `Mc`。它和 `NON_SPACING_MARK`（`Mn`）的区别在于 `Mc` 字符在组合时自身占据宽度。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#combining-spacing-mark-basic -->
```java
char mcs = '\u0903';
System.out.println("COMBINING_SPACING_MARK = " + Character.COMBINING_SPACING_MARK);
// => COMBINING_SPACING_MARK = 8
System.out.println(String.format("U+%04X 的 getType = ", (int) mcs) + Character.getType(mcs));
// => U+0903 的 getType = 8
System.out.println("getType(ch) == COMBINING_SPACING_MARK -> "
        + (Character.getType(mcs) == Character.COMBINING_SPACING_MARK));
// => getType(ch) == COMBINING_SPACING_MARK -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Mc -> " + (Character.getType('A') == Character.COMBINING_SPACING_MARK));
// => 'A' 的 getType = 1，是 Mc -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#COMBINING_SPACING_MARK}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#NON_SPACING_MARK}}：不占间距的组合标记类别
- [`Character`](../index.md)：这个类型的全部成员
