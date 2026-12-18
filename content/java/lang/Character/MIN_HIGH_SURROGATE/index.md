---
title: MIN_HIGH_SURROGATE
compat: java.lang.Character#MIN_HIGH_SURROGATE
---

# MIN_HIGH_SURROGATE

```java
public static final char MIN_HIGH_SURROGATE
```

## 描述

`Character` 的 **`MIN_HIGH_SURROGATE`** 常量是 UTF-16 编码中高代理码元（high-surrogate code unit，也叫 leading-surrogate）的最小值，固定为 `'\uD800'`。

## 字段值

类型 `char`，编译期常量，值为 `'\uD800'`（十进制 `55296`，码位 `U+D800`）。

UTF-16 里 BMP 之外的补充字符要拆成「高代理 + 低代理」两个 `char` 存放：高代理的取值范围是 `U+D800` 到 `U+DBFF`，本常量正是这段区间的起点，与低代理的下界 {{Jref java.lang.Character#MIN_LOW_SURROGATE}} 首尾相对。判断一个 `char` 是否落在高代理区间可用 `Character.isHighSurrogate(ch)`，它等价于 `ch >= MIN_HIGH_SURROGATE && ch <= MAX_HIGH_SURROGATE`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#min-high-surrogate-basic -->
```java
System.out.println("MIN_HIGH_SURROGATE = " + (int) Character.MIN_HIGH_SURROGATE
        + " (U+" + Integer.toHexString(Character.MIN_HIGH_SURROGATE).toUpperCase() + ")");
// => MIN_HIGH_SURROGATE = 55296 (U+D800)
System.out.println("isHighSurrogate(MIN_HIGH_SURROGATE) -> "
        + Character.isHighSurrogate(Character.MIN_HIGH_SURROGATE));
// => isHighSurrogate(MIN_HIGH_SURROGATE) -> true
System.out.println("MIN_HIGH_SURROGATE == '\\uD800' -> "
        + (Character.MIN_HIGH_SURROGATE == '\uD800'));
// => MIN_HIGH_SURROGATE == '\uD800' -> true
System.out.println("前一个值 U+D7FF 是代理码元吗 -> "
        + Character.isSurrogate((char) (Character.MIN_HIGH_SURROGATE - 1)));
// => 前一个值 U+D7FF 是代理码元吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_HIGH_SURROGATE}}

## 参见

- {{Jref java.lang.Character#MAX_HIGH_SURROGATE}}：高代理码元的上界
- {{Jref java.lang.Character#MIN_LOW_SURROGATE}}：低代理码元的下界
- {{Jref java.lang.Character#isHighSurrogate}}：判断一个 `char` 是否落在高代理区间
- [`Character`](../index.md)：这个类型的全部成员
