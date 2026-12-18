---
title: MIN_LOW_SURROGATE
compat: java.lang.Character#MIN_LOW_SURROGATE
---

# MIN_LOW_SURROGATE

```java
public static final char MIN_LOW_SURROGATE
```

## 描述

`Character` 的 **`MIN_LOW_SURROGATE`** 常量是 UTF-16 编码中低代理码元（low-surrogate code unit，也叫 trailing-surrogate）的最小值，固定为 `'\uDC00'`。

## 字段值

类型 `char`，编译期常量，值为 `'\uDC00'`（十进制 `56320`，码位 `U+DC00`）。

低代理码元的取值范围是 `U+DC00` 到 `U+DFFF`，必须紧跟在某个高代理码元之后才能与它拼成一个补充字符。本常量的前一个值 `U+DBFF` 仍然是高代理（{{Jref java.lang.Character#MAX_HIGH_SURROGATE}}），这也正是高、低代理两段区间的分界。判断一个 `char` 是否是低代理可用 `Character.isLowSurrogate(ch)`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#min-low-surrogate-basic -->
```java
System.out.println("MIN_LOW_SURROGATE = " + (int) Character.MIN_LOW_SURROGATE
        + " (U+" + Integer.toHexString(Character.MIN_LOW_SURROGATE).toUpperCase() + ")");
// => MIN_LOW_SURROGATE = 56320 (U+DC00)
System.out.println("isLowSurrogate(MIN_LOW_SURROGATE) -> "
        + Character.isLowSurrogate(Character.MIN_LOW_SURROGATE));
// => isLowSurrogate(MIN_LOW_SURROGATE) -> true
System.out.println("MIN_LOW_SURROGATE == '\\uDC00' -> "
        + (Character.MIN_LOW_SURROGATE == '\uDC00'));
// => MIN_LOW_SURROGATE == '\uDC00' -> true
System.out.println("前一个值 U+DBFF 是低代理吗 -> "
        + Character.isLowSurrogate((char) (Character.MIN_LOW_SURROGATE - 1)));
// => 前一个值 U+DBFF 是低代理吗 -> false
System.out.println("前一个值 U+DBFF 是高代理吗 -> "
        + Character.isHighSurrogate((char) (Character.MIN_LOW_SURROGATE - 1)));
// => 前一个值 U+DBFF 是高代理吗 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_LOW_SURROGATE}}

## 参见

- {{Jref java.lang.Character#MIN_HIGH_SURROGATE}}：高代理码元的下界
- {{Jref java.lang.Character#MAX_LOW_SURROGATE}}：低代理码元的上界
- {{Jref java.lang.Character#isLowSurrogate}}：判断一个 `char` 是否落在低代理区间
- [`Character`](../index.md)：这个类型的全部成员
