---
title: MODIFIER_LETTER
compat: java.lang.Character#MODIFIER_LETTER
---

# MODIFIER_LETTER

```java
public static final byte MODIFIER_LETTER
```

## 描述

`Character` 的 **`MODIFIER_LETTER`** 常量是 Unicode 通用类别「修饰字母」（Modifier Letter）的类别值，固定为 `4`。

## 字段值

类型 `byte`，编译期常量，值为 `4`，对应 Unicode 通用类别 `Lm`（Modifier_Letter）。

修饰字母是外形像字母、但通常附着在其他字母上起修饰或标音作用的字符，例如 U+02B0（`ʰ`，MODIFIER LETTER SMALL H）。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于修饰字母类；普通小写字母 `'a'` 的类别是 `LOWERCASE_LETTER`，不属于此类。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#modifier-letter-basic -->
```java
char lm = '\u02B0';
System.out.println("MODIFIER_LETTER = " + Character.MODIFIER_LETTER);
// => MODIFIER_LETTER = 4
System.out.println(String.format("U+%04X 的 getType = ", (int) lm) + Character.getType(lm));
// => U+02B0 的 getType = 4
System.out.println("getType(U+02B0) == MODIFIER_LETTER -> "
        + (Character.getType(lm) == Character.MODIFIER_LETTER));
// => getType(U+02B0) == MODIFIER_LETTER -> true
System.out.println("'a' 的 getType = " + Character.getType('a')
        + "，是 Lm 吗 -> " + (Character.getType('a') == Character.MODIFIER_LETTER));
// => 'a' 的 getType = 2，是 Lm 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MODIFIER_LETTER}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#MODIFIER_SYMBOL}}：相近的「修饰符号」类别
- {{Jref java.lang.Character#OTHER_LETTER}}：不带大小写的其他字母类别
- [`Character`](../index.md)：这个类型的全部成员
