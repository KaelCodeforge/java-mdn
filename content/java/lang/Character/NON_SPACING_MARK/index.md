---
title: NON_SPACING_MARK
compat: java.lang.Character#NON_SPACING_MARK
---

# NON_SPACING_MARK

```java
public static final byte NON_SPACING_MARK
```

## 描述

`Character` 的 **`NON_SPACING_MARK`** 常量是 Unicode 通用类别「非间距标记」（Nonspacing Mark）的类别值，固定为 `6`。

## 字段值

类型 `byte`，编译期常量，值为 `6`，对应 Unicode 通用类别 `Mn`（Nonspacing_Mark）。

非间距标记是组合在基础字符上的附加符号，通常画在前一个字符的上方或下方、本身不占用额外前进宽度，例如 U+0300（组合用重音符 `◌̀`）。它与另两类标记不同：组合用空格标记属于 `COMBINING_SPACING_MARK`，包围标记属于 `ENCLOSING_MARK`。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于非间距标记。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#non-spacing-mark-basic -->
```java
char mn = '\u0300';
System.out.println("NON_SPACING_MARK = " + Character.NON_SPACING_MARK);
// => NON_SPACING_MARK = 6
System.out.println(String.format("U+%04X 的 getType = ", (int) mn) + Character.getType(mn));
// => U+0300 的 getType = 6
System.out.println("getType(U+0300) == NON_SPACING_MARK -> "
        + (Character.getType(mn) == Character.NON_SPACING_MARK));
// => getType(U+0300) == NON_SPACING_MARK -> true
System.out.println("'a' 的 getType = " + Character.getType('a')
        + "，是 Mn 吗 -> " + (Character.getType('a') == Character.NON_SPACING_MARK));
// => 'a' 的 getType = 2，是 Mn 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#NON_SPACING_MARK}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#COMBINING_SPACING_MARK}}：会占宽度的组合标记类别
- {{Jref java.lang.Character#ENCLOSING_MARK}}：包围标记类别
- [`Character`](../index.md)：这个类型的全部成员
