---
title: PARAGRAPH_SEPARATOR
compat: java.lang.Character#PARAGRAPH_SEPARATOR
---

# PARAGRAPH_SEPARATOR

```java
public static final byte PARAGRAPH_SEPARATOR
```

## 描述

`Character` 的 **`PARAGRAPH_SEPARATOR`** 常量是 Unicode 通用类别「段落分隔符」（Paragraph Separator）的类别值，固定为 `14`。

## 字段值

类型 `byte`，编译期常量，值为 `14`，对应 Unicode 通用类别 `Zp`（Paragraph_Separator）。

段落分隔符表示文本中段落之间的边界，在 Unicode 中只有 U+2029 PARAGRAPH SEPARATOR 这一个字符属于该类。它不同于换行符 `'\n'`（属于 `CONTROL`）和行分隔符 U+2028（属于 `LINE_SEPARATOR`）。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符是段落分隔符。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#paragraph-separator-basic -->
```java
char zp = '\u2029';
System.out.println("PARAGRAPH_SEPARATOR = " + Character.PARAGRAPH_SEPARATOR);
// => PARAGRAPH_SEPARATOR = 14
System.out.println(String.format("U+%04X 的 getType = ", (int) zp) + Character.getType(zp));
// => U+2029 的 getType = 14
System.out.println("getType(U+2029) == PARAGRAPH_SEPARATOR -> "
        + (Character.getType(zp) == Character.PARAGRAPH_SEPARATOR));
// => getType(U+2029) == PARAGRAPH_SEPARATOR -> true
System.out.println("'\\n' 的 getType = " + Character.getType('\n')
        + "，是 Zp 吗 -> " + (Character.getType('\n') == Character.PARAGRAPH_SEPARATOR));
// => '\n' 的 getType = 15，是 Zp 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#PARAGRAPH_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#LINE_SEPARATOR}}：行分隔符类别
- {{Jref java.lang.Character#SPACE_SEPARATOR}}：空格分隔符类别
- [`Character`](../index.md)：这个类型的全部成员
