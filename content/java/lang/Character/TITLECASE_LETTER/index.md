---
title: TITLECASE_LETTER
compat: java.lang.Character#TITLECASE_LETTER
---

# TITLECASE_LETTER

```java
public static final byte TITLECASE_LETTER
```

## 描述

`Character` 的 **`TITLECASE_LETTER`** 常量是 Unicode 通用类别「标题大写字母」（Titlecase Letter）的类别值，固定为 `3`。

## 字段值

类型 `byte`，编译期常量，值为 `3`，对应 Unicode 通用类别 `Lt`（Titlecase_Letter）。

标题大写字母用于少数二合字母在词首（标题式写法）时的形式，例如 U+01C5（`ǅ`，LATIN CAPITAL LETTER D WITH SMALL LETTER Z WITH CARON）。它既不是普通的大写字母 `Lu`，也不是小写字母 `Ll`，例如 `'A'` 的类别是 `UPPERCASE_LETTER`。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符是标题大写字母。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#titlecase-letter-basic -->
```java
char lt = '\u01C5';
System.out.println("TITLECASE_LETTER = " + Character.TITLECASE_LETTER);
// => TITLECASE_LETTER = 3
System.out.println(String.format("U+%04X 的 getType = ", (int) lt) + Character.getType(lt));
// => U+01C5 的 getType = 3
System.out.println("getType(U+01C5) == TITLECASE_LETTER -> "
        + (Character.getType(lt) == Character.TITLECASE_LETTER));
// => getType(U+01C5) == TITLECASE_LETTER -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Lt 吗 -> " + (Character.getType('A') == Character.TITLECASE_LETTER));
// => 'A' 的 getType = 1，是 Lt 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#TITLECASE_LETTER}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#OTHER_LETTER}}：不带大小写的其他字母类别
- {{Jref java.lang.Character#MODIFIER_LETTER}}：修饰字母类别
- [`Character`](../index.md)：这个类型的全部成员
