---
title: MIN_SUPPLEMENTARY_CODE_POINT
compat: java.lang.Character#MIN_SUPPLEMENTARY_CODE_POINT
---

# MIN_SUPPLEMENTARY_CODE_POINT

```java
public static final int MIN_SUPPLEMENTARY_CODE_POINT
```

## 描述

`Character` 的 **`MIN_SUPPLEMENTARY_CODE_POINT`** 常量是 Unicode 补充码位（supplementary code point）的最小值，固定为 `0x010000`（即 `U+10000`）。

## 字段值

类型 `int`，编译期常量，值为 `0x010000`（十进制 `65536`）。

Unicode 码位以 `U+0000` 到 `U+FFFF` 的基本多文种平面（BMP）为主，再往上到 {{Jref java.lang.Character#MAX_CODE_POINT}}（`U+10FFFF`）称为补充码位，本常量就是补充区间的起点，它与 BMP 的上界 `0xFFFF` 紧邻。补充码位无法用单个 `char` 表示，在 UTF-16 中必须写成一对代理码元，所以 `Character.charCount(MIN_SUPPLEMENTARY_CODE_POINT)` 为 `2`、`Character.toChars(MIN_SUPPLEMENTARY_CODE_POINT).length` 也为 `2`。判断一个 `int` 是否落在补充区间可用 `Character.isSupplementaryCodePoint`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#min-supplementary-code-point-basic -->
```java
System.out.println("MIN_SUPPLEMENTARY_CODE_POINT = " + Character.MIN_SUPPLEMENTARY_CODE_POINT
        + " (U+" + Integer.toHexString(Character.MIN_SUPPLEMENTARY_CODE_POINT).toUpperCase() + ")");
// => MIN_SUPPLEMENTARY_CODE_POINT = 65536 (U+10000)
System.out.println("isSupplementaryCodePoint(0x10000) -> "
        + Character.isSupplementaryCodePoint(Character.MIN_SUPPLEMENTARY_CODE_POINT));
// => isSupplementaryCodePoint(0x10000) -> true
System.out.println("isSupplementaryCodePoint(0xFFFF) -> "
        + Character.isSupplementaryCodePoint(Character.MIN_SUPPLEMENTARY_CODE_POINT - 1));
// => isSupplementaryCodePoint(0xFFFF) -> false
System.out.println("isBmpCodePoint(0x10000) -> "
        + Character.isBmpCodePoint(Character.MIN_SUPPLEMENTARY_CODE_POINT));
// => isBmpCodePoint(0x10000) -> false
System.out.println("toChars(0x10000).length -> "
        + Character.toChars(Character.MIN_SUPPLEMENTARY_CODE_POINT).length);
// => toChars(0x10000).length -> 2
System.out.println("charCount(0x10000) -> "
        + Character.charCount(Character.MIN_SUPPLEMENTARY_CODE_POINT));
// => charCount(0x10000) -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_SUPPLEMENTARY_CODE_POINT}}

## 参见

- {{Jref java.lang.Character#MAX_CODE_POINT}}：Unicode 码位的最大值 `U+10FFFF`
- {{Jref java.lang.Character#MIN_CODE_POINT}}：Unicode 码位的最小值 `U+0000`
- {{Jref java.lang.Character#isSupplementaryCodePoint}}：判断码位是否属于补充区间
- {{Jref java.lang.Character#isBmpCodePoint}}：判断码位是否在 BMP 内
- [`Character`](../index.md)：这个类型的全部成员
