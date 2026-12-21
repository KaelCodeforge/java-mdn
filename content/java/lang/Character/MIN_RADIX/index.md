---
title: MIN_RADIX
compat: java.lang.Character#MIN_RADIX
---

# MIN_RADIX

```java
public static final int MIN_RADIX
```

## 描述

`Character` 的 **`MIN_RADIX`** 常量是字符串与数字互转时允许使用的最小进制，固定为 `2`。该常量的值是进制转换方法（例如 `Character.digit`、`Character.forDigit` 以及 `Integer` 类的 `toString` 方法）中 `radix` 参数所允许的最小值。

## 字段值

类型 `int`，编译期常量，值为 `2`。

`Character.digit`、`Character.forDigit` 以及 `Integer.toString(int, int)` 这类带 `radix` 参数的进制转换方法只接受 `MIN_RADIX` 到 {{Jref java.lang.Character#MAX_RADIX}}（`36`）之间的进制。最小进制取 `2`，因为二进制是能表示数字的最小进位制；在进制 `2` 下，只有 `0` 和 `1` 是有效数字，`Character.digit('2', MIN_RADIX)` 返回 `-1`，`Character.forDigit(2, MIN_RADIX)` 返回 `'\u0000'`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#min-radix-basic -->
```java
System.out.println("MIN_RADIX = " + Character.MIN_RADIX);
// => MIN_RADIX = 2
System.out.println("Integer.toString(10, MIN_RADIX) -> "
        + Integer.toString(10, Character.MIN_RADIX));
// => Integer.toString(10, MIN_RADIX) -> 1010
System.out.println("Character.digit('1', MIN_RADIX) -> "
        + Character.digit('1', Character.MIN_RADIX));
// => Character.digit('1', MIN_RADIX) -> 1
System.out.println("Character.digit('2', MIN_RADIX) -> "
        + Character.digit('2', Character.MIN_RADIX));
// => Character.digit('2', MIN_RADIX) -> -1
System.out.println("Character.forDigit(1, MIN_RADIX) -> "
        + Character.forDigit(1, Character.MIN_RADIX));
// => Character.forDigit(1, MIN_RADIX) -> 1
System.out.println("Character.forDigit(2, MIN_RADIX) 的 int 值 -> "
        + (int) Character.forDigit(2, Character.MIN_RADIX));
// => Character.forDigit(2, MIN_RADIX) 的 int 值 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_RADIX}}

## 参见

- {{Jref java.lang.Character#MAX_RADIX}}：允许的最大进制 `36`
- {{Jref java.lang.Character#digit-char-int}}：按给定进制把字符转成数值
- {{Jref java.lang.Character#forDigit}}：把数值按给定进制转成字符
- [`Character`](../index.md)：这个类型的全部成员
