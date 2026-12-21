---
title: MIN_SURROGATE
compat: java.lang.Character#MIN_SURROGATE
---

# MIN_SURROGATE

```java
public static final char MIN_SURROGATE
```

## 描述

`Character` 的 **`MIN_SURROGATE`** 常量是 UTF-16 编码中代理码元（surrogate code unit）的最小值，固定为 `'\uD800'`。

## 字段值

类型 `char`，编译期常量，值为 `'\uD800'`（十进制 `55296`，码位 `U+D800`），定义式就是 `MIN_HIGH_SURROGATE`。

代理码元的范围是 `U+D800` 到 {{Jref java.lang.Character#MAX_SURROGATE}}（`U+DFFF`），其中 `U+D800` 到 `U+DBFF` 用作高代理、`U+DC00` 到 `U+DFFF` 用作低代理，因此最小值恰好是高代理的下界 {{Jref java.lang.Character#MIN_HIGH_SURROGATE}}。单独的代理码元不是合法的 Unicode 字符，只是 UTF-16 编码的组成部分；`Character.isSurrogate(ch)` 可以判断一个 `char` 是否属于这段区间。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#min-surrogate-basic -->
```java
System.out.println("MIN_SURROGATE = " + (int) Character.MIN_SURROGATE
        + " (U+" + Integer.toHexString(Character.MIN_SURROGATE).toUpperCase() + ")");
// => MIN_SURROGATE = 55296 (U+D800)
System.out.println("MIN_SURROGATE == MIN_HIGH_SURROGATE -> "
        + (Character.MIN_SURROGATE == Character.MIN_HIGH_SURROGATE));
// => MIN_SURROGATE == MIN_HIGH_SURROGATE -> true
System.out.println("isSurrogate(MIN_SURROGATE) -> "
        + Character.isSurrogate(Character.MIN_SURROGATE));
// => isSurrogate(MIN_SURROGATE) -> true
System.out.println("MIN_SURROGATE == '\\uD800' -> "
        + (Character.MIN_SURROGATE == '\uD800'));
// => MIN_SURROGATE == '\uD800' -> true
System.out.println("前一个值 U+D7FF 是代理码元吗 -> "
        + Character.isSurrogate((char) (Character.MIN_SURROGATE - 1)));
// => 前一个值 U+D7FF 是代理码元吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_SURROGATE}}

## 参见

- {{Jref java.lang.Character#MIN_HIGH_SURROGATE}}：高代理码元的下界，也是本常量的值
- {{Jref java.lang.Character#MAX_SURROGATE}}：代理码元的上界 `U+DFFF`
- {{Jref java.lang.Character#isSurrogate}}：判断一个 `char` 是否为代理码元
- [`Character`](../index.md)：这个类型的全部成员
