---
title: MIN_VALUE
compat: java.lang.Character#MIN_VALUE
---

# MIN_VALUE

```java
public static final char MIN_VALUE
```

## 描述

`Character` 的 **`MIN_VALUE`** 常量是 `char` 类型能表示的最小值，固定为 `'\u0000'`。

## 字段值

类型 `char`，编译期常量，值为 `'\u0000'`（十进制 `0`，码位 `U+0000`）。

`char` 是无符号的 16 位整数，取值范围是 `0` 到 `65535`，没有负数，所以最小值就是 `0`。它对应的字符是 Unicode 的空字符 NUL，`Character.isISOControl(Character.MIN_VALUE)` 为 `true`。相对地，`char` 的最大值 {{Jref java.lang.Character#MAX_VALUE}} 是 `'\uFFFF'`（`65535`）。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#min-value-basic -->
```java
System.out.println("MIN_VALUE = " + (int) Character.MIN_VALUE);
// => MIN_VALUE = 0
System.out.println("MIN_VALUE == '\\u0000' -> " + (Character.MIN_VALUE == '\u0000'));
// => MIN_VALUE == '\u0000' -> true
System.out.println("MIN_VALUE == 0 -> " + (Character.MIN_VALUE == 0));
// => MIN_VALUE == 0 -> true
System.out.println("isISOControl(MIN_VALUE) -> "
        + Character.isISOControl(Character.MIN_VALUE));
// => isISOControl(MIN_VALUE) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_VALUE}}

## 参见

- {{Jref java.lang.Character#MAX_VALUE}}：`char` 的最大值 `'\uFFFF'`
- {{Jref java.lang.Character#MIN_CODE_POINT}}：Unicode 最小码位 `U+0000`
- {{Jref java.lang.Character#isISOControl-char}}：判断字符是否为 ISO 控制字符
- [`Character`](../index.md)：这个类型的全部成员
