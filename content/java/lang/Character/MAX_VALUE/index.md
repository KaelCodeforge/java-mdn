---
title: MAX_VALUE
compat: java.lang.Character#MAX_VALUE
---

# MAX_VALUE

```java
public static final char MAX_VALUE
```

## 描述

`char` 类型能表示的最大值，常量 `\uFFFF`（十进制 `65535`）。无符号 16 位字符的所有取值都在 `\u0000` 到 `\uFFFF` 之间。

## 字段值

类型 `char`，值为 `'\uFFFF'`（`0xFFFF`）。它只是单个 `char` 的最大值，Unicode 码点的最大值更大，见 `MAX_CODE_POINT`。`char` 参与算术运算会先提升为 `int`，结果转回 `char` 时超出部分被截断。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#max-value-basic -->
```java
System.out.println("MAX_VALUE = " + (int) Character.MAX_VALUE);
// => MAX_VALUE = 65535
System.out.println(String.format("MAX_VALUE 十六进制 = U+%04X", (int) Character.MAX_VALUE));
// => MAX_VALUE 十六进制 = U+FFFF
System.out.println("isBmpCodePoint(MAX_VALUE) -> " + Character.isBmpCodePoint(Character.MAX_VALUE));
// => isBmpCodePoint(MAX_VALUE) -> true
System.out.println("isValidCodePoint(MAX_VALUE) -> " + Character.isValidCodePoint(Character.MAX_VALUE));
// => isValidCodePoint(MAX_VALUE) -> true
System.out.println("MAX_VALUE + 1 转回 char 的整数值 -> " + (int) (char) (Character.MAX_VALUE + 1));
// => MAX_VALUE + 1 转回 char 的整数值 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MAX_VALUE}}

## 参见

- {{Jref java.lang.Character#MIN_VALUE}}：char 类型的最小值
- {{Jref java.lang.Character#MAX_CODE_POINT}}：Unicode 码点的最大值
- [`Character`](../index.md)：这个类型的全部成员
