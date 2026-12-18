---
title: LINE_SEPARATOR
compat: java.lang.Character#LINE_SEPARATOR
---

# LINE_SEPARATOR

```java
public static final byte LINE_SEPARATOR
```

## 描述

Unicode 通用类别 `Zl`（Line Separator，行分隔符）的类别常量。行分隔符 U+2028 属于这一类，`Character.getType('\u2028')` 返回这个值。

## 字段值

类型 `byte`，值为 `13`，表示通用类别 `Zl`。换行符 `\n`（U+000A）的类别是 `CONTROL`（Cc），不是 `Zl`；段分隔符 U+2029 的类别是 `PARAGRAPH_SEPARATOR`（Zp）。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#line-separator-basic -->
```java
char zl = '\u2028';
System.out.println("LINE_SEPARATOR = " + Character.LINE_SEPARATOR);
// => LINE_SEPARATOR = 13
System.out.println(String.format("U+%04X 的 getType = ", (int) zl) + Character.getType(zl));
// => U+2028 的 getType = 13
System.out.println("getType(U+2028) == LINE_SEPARATOR -> "
        + (Character.getType(zl) == Character.LINE_SEPARATOR));
// => getType(U+2028) == LINE_SEPARATOR -> true
System.out.println("'\\n' 的 getType = " + Character.getType('\n')
        + "，是 Zl -> " + (Character.getType('\n') == Character.LINE_SEPARATOR));
// => '\n' 的 getType = 15，是 Zl -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#LINE_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#PARAGRAPH_SEPARATOR}}：段落分隔符类别 Zp
- [`Character`](../index.md)：这个类型的全部成员
