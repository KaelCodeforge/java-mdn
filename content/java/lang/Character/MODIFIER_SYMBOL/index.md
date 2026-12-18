---
title: MODIFIER_SYMBOL
compat: java.lang.Character#MODIFIER_SYMBOL
---

# MODIFIER_SYMBOL

```java
public static final byte MODIFIER_SYMBOL
```

## 描述

`Character` 的 **`MODIFIER_SYMBOL`** 常量是 Unicode 通用类别「修饰符号」（Modifier Symbol）的类别值，固定为 `27`。

## 字段值

类型 `byte`，编译期常量，值为 `27`，对应 Unicode 通用类别 `Sk`（Modifier_Symbol）。

修饰符号是用来修饰相邻符号的字符，常见的有脱字符 `^`（U+005E）、反引号 `` ` ``（U+0060）、尖音符 `´`（U+00B4）等。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于修饰符号类；`'+'` 是数学符号、`'$'` 是货币符号，都不属于此类。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#modifier-symbol-basic -->
```java
char sk = '^';
System.out.println("MODIFIER_SYMBOL = " + Character.MODIFIER_SYMBOL);
// => MODIFIER_SYMBOL = 27
System.out.println(String.format("U+%04X 的 getType = ", (int) sk) + Character.getType(sk));
// => U+005E 的 getType = 27
System.out.println("getType('^') == MODIFIER_SYMBOL -> "
        + (Character.getType(sk) == Character.MODIFIER_SYMBOL));
// => getType('^') == MODIFIER_SYMBOL -> true
System.out.println("'a' 的 getType = " + Character.getType('a')
        + "，是 Sk 吗 -> " + (Character.getType('a') == Character.MODIFIER_SYMBOL));
// => 'a' 的 getType = 2，是 Sk 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MODIFIER_SYMBOL}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#OTHER_SYMBOL}}：其他符号类别
- {{Jref java.lang.Character#MODIFIER_LETTER}}：相近的「修饰字母」类别
- [`Character`](../index.md)：这个类型的全部成员
