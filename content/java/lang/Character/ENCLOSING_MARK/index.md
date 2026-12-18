---
title: ENCLOSING_MARK
compat: java.lang.Character#ENCLOSING_MARK
---

# ENCLOSING_MARK

```java
public static final byte ENCLOSING_MARK
```

## 描述

Unicode 通用类别 `Me`（Enclosing Mark，包围标记）的类别常量。包围标记是与其他字符组合、从四周包围基字符的记号，例如 U+20DD COMBINING ENCLOSING CIRCLE，`Character.getType('\u20DD')` 返回这个值。

## 字段值

类型 `byte`，值为 `7`，表示通用类别 `Me`。它属于标记（Mark）大类，与非间距标记 `NON_SPACING_MARK`、组合间距标记 `COMBINING_SPACING_MARK` 并列。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#enclosing-mark-basic -->
```java
char me = '\u20DD';
System.out.println("ENCLOSING_MARK = " + Character.ENCLOSING_MARK);
// => ENCLOSING_MARK = 7
System.out.println(String.format("U+%04X 的 getType = ", (int) me) + Character.getType(me));
// => U+20DD 的 getType = 7
System.out.println("getType(U+20DD) == ENCLOSING_MARK -> "
        + (Character.getType(me) == Character.ENCLOSING_MARK));
// => getType(U+20DD) == ENCLOSING_MARK -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Me -> " + (Character.getType('A') == Character.ENCLOSING_MARK));
// => 'A' 的 getType = 1，是 Me -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#ENCLOSING_MARK}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#COMBINING_SPACING_MARK}}：另一类组合标记 Mc
- [`Character`](../index.md)：这个类型的全部成员
