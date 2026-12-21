---
title: SPACE_SEPARATOR
compat: java.lang.Character#SPACE_SEPARATOR
---

# SPACE_SEPARATOR

```java
public static final byte SPACE_SEPARATOR
```

## 描述

`Character` 的 **`SPACE_SEPARATOR`** 常量是 Unicode 通用类别「空格分隔符」（Space Separator）的类别值，固定为 `12`。

## 字段值

类型 `byte`，编译期常量，值为 `12`，对应 Unicode 通用类别 `Zs`（Space_Separator）。

空格分隔符是不换行、占据宽度的空白字符，包括普通空格 `' '`（U+0020）、不换行空格 U+00A0、全角空格 U+3000 等。制表符 `'\t'`、换行符 `'\n'` 属于 `CONTROL`，不归此类；想判断一个字符是否为空白，可以看 `Character.isSpaceChar(ch)`（只认 `Zs`、`Zl`、`Zp`）或 `Character.isWhitespace(ch)`（范围更宽）。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符是空格分隔符。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#space-separator-basic -->
```java
char zs = ' ';
System.out.println("SPACE_SEPARATOR = " + Character.SPACE_SEPARATOR);
// => SPACE_SEPARATOR = 12
System.out.println(String.format("U+%04X 的 getType = ", (int) zs) + Character.getType(zs));
// => U+0020 的 getType = 12
System.out.println("getType(' ') == SPACE_SEPARATOR -> "
        + (Character.getType(zs) == Character.SPACE_SEPARATOR));
// => getType(' ') == SPACE_SEPARATOR -> true
System.out.println("'\\t' 的 getType = " + Character.getType('\t')
        + "，是 Zs 吗 -> " + (Character.getType('\t') == Character.SPACE_SEPARATOR));
// => '\t' 的 getType = 15，是 Zs 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#SPACE_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#PARAGRAPH_SEPARATOR}}：段落分隔符类别
- {{Jref java.lang.Character#isSpaceChar-char}}：判断是否为 Unicode 空白字符
- [`Character`](../index.md)：这个类型的全部成员
